package work.guigen.knowledge.spoon;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import spoon.Launcher;
import spoon.SpoonAPI;
import spoon.reflect.CtModel;
import spoon.reflect.code.CtConstructorCall;
import spoon.reflect.code.CtFieldRead;
import spoon.reflect.declaration.*;
import spoon.reflect.visitor.filter.AbstractFilter;
import spoon.reflect.visitor.filter.TypeFilter;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class ExampleTest {

    /**
     * Example rule: never use the TreeSet constructor
     */

    @Test
    void noTreeSet() throws Exception {
        SpoonAPI spoon = new Launcher();
        spoon.addInputResource("src/main/java/");
        spoon.buildModel();

        assertEquals(0, spoon.getFactory().Package().getRootPackage().getElements(new AbstractFilter<CtConstructorCall>() {
            @Override
            public boolean matches(CtConstructorCall element) {
                return element.getType().getActualClass().equals(TreeSet.class);
            }

            ;
        }).size());
    }

    /**
     * Example rule: all test classes must start or end with “Test”
     */
    @Test
    public void testGoodTestClassNames() throws Exception {
        SpoonAPI spoon = new Launcher();
        spoon.addInputResource("src/test/java/");
        spoon.buildModel();

        for (CtMethod<?> meth : spoon.getModel().getRootPackage().getElements(new TypeFilter<CtMethod>(CtMethod.class) {
            @Override
            public boolean matches(CtMethod element) {
                return super.matches(element) && element.getAnnotation(Test.class) != null;
            }
        })) {
            assertTrue(meth.getParent(CtClass.class).getSimpleName().startsWith("Test") || meth.getParent(CtClass.class).getSimpleName().endsWith("Test"));
        }
    }

    /**
     * Example rule: all public methods must be documented
     */
    @Test
    public void testDocumentation() throws Exception {
        SpoonAPI spoon = new Launcher();
        spoon.addInputResource("src/main/java/");
        spoon.buildModel();
        List<String> notDocumented = new ArrayList<>();
        for (CtMethod method : spoon.getModel().getElements(new TypeFilter<>(CtMethod.class))) {
            // now we see whether this should be documented
            if (method.hasModifier(ModifierKind.PUBLIC)
                    && method.getTopDefinitions().size() == 0 // optional: only the top declarations should be documented (not the overriding methods which are lower in the hierarchy)
            ) {
                // is it really well documented?
                if (method.getDocComment().length() < 20) { // at least 20 characters
                    notDocumented.add(method.getParent(CtType.class).getQualifiedName() + "#" + method.getSignature());
                }
            }
        }
        if (notDocumented.size() > 0) {
            fail(notDocumented.size() + " public methods should be documented with proper API documentation: \n" + StringUtils.join(notDocumented, "\n"));
        }
    }

    /**
     * Example rule: all private fields mustn’t be unused.
     */
    @Test
    public void testExampleRule() {
        // Step 1: create model
        SpoonAPI spoon = new Launcher();
        spoon.addInputResource("src/main/java/");
        CtModel model = spoon.buildModel();
        // Step2: Query the model for all fields
        List<CtField<?>> fields = model.getElements(new TypeFilter<>(CtField.class));
        // Step 3: Remove fields not matching conditions. Our conditions here are:
        // 1. Only private fields
        // 2. No serialization fields
        // Filter non private fields
        fields.removeIf(v -> !v.isPrivate());
        // remove fields for serialization gods
        fields.removeIf(v -> v.getSimpleName().equals("serialVersionUID"));
        // Step 4: Query the model for all fieldReads
        List<CtFieldRead<?>> fieldRead = model.getElements(new TypeFilter<>(CtFieldRead.class));
        // some fieldReads have no variable declaration
        fieldRead.removeIf(v -> v.getVariable().getFieldDeclaration() == null);
        // convert to HashSet for faster lookup. We trade memory for lookup speed.
        // Step 5: Query every fieldRead for there declaring field
        HashSet<CtField<?>> lookUp = fieldRead.stream()
                .map(CtFieldRead::getVariable)
                .map(v -> v.getFieldDeclaration())
                .collect(Collectors.toCollection(HashSet::new));
        // Step 6: Lookup every field in the set. The set contains all fields, that have a read.
        List<CtField<?>> fieldsWithRead = fields.stream()
                // 	 every field must have a read
                .filter(field -> lookUp.contains(field))
                .collect(Collectors.toList());
        // Step 7: Remove the fields having a read from the set of fields.
        fields.removeAll(fieldsWithRead);
        // Step 8: Lets compare our result. if the set is empty, every field has a read, otherwise print the fields without read.
        assertEquals(Collections.emptyList(), fields);
    }
}
