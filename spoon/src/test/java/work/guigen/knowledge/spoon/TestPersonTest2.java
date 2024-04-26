package work.guigen.knowledge.spoon;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import spoon.Launcher;
import spoon.reflect.declaration.*;
import spoon.reflect.factory.CodeFactory;
import spoon.reflect.factory.CoreFactory;
import spoon.reflect.factory.Factory;
import spoon.reflect.factory.PackageFactory;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestPersonTest2 {
    @SneakyThrows
    @Test
    public void testPerson() {
        Launcher launcher = new Launcher();
        Factory factory = launcher.getFactory();
        CoreFactory core = factory.Core();
        CodeFactory code = factory.Code();
        CtCompilationUnit compilationUnit = factory.createCompilationUnit();
        // package
        PackageFactory packageFactory = factory.Package();
        String packageName = "work.guigen.knowledge.spoon.mock";
        CtPackage ctPackage = packageFactory.getOrCreate(packageName);
        compilationUnit.setDeclaredPackage(ctPackage);
        // import
        List<CtImport> imports = new ArrayList<>();
        imports.add(factory.createUnresolvedImport("lombok.AllArgsConstructor", false));
        imports.add(factory.createUnresolvedImport("lombok.Builder", false));
        imports.add(factory.createUnresolvedImport("lombok.Data", false));
        imports.add(factory.createUnresolvedImport("lombok.NoArgsConstructor", false));

        compilationUnit.setImports(imports);
        // type
        CtClass<?> ctClass = factory.Class().create("Foo");
        ctClass.setModifiers(Set.of(
                ModifierKind.PUBLIC
        ));
        // annotation
        CtAnnotationType<?> ctAnnotationType = factory.Annotation().create("lombok.Data");
        CtAnnotation<?> annotation = factory.Core().createAnnotation()
                .setAnnotationType(ctAnnotationType.getReference());
        ctClass.addAnnotation(annotation);
        // method
        CtMethod<Void> ctMethod = factory.Method().create(ctClass, new HashSet<>(),
                factory.Type().voidPrimitiveType(),
                "testHello",
                new ArrayList<>(),
                new HashSet<>());
        ctMethod.setModifiers(Set.of(ModifierKind.PUBLIC));
        // block
        ctMethod.setBody(core.createBlock()
                .addStatement(code.createCodeSnippetStatement(null)));

        compilationUnit.setDeclaredTypes(List.of(ctClass));


        System.out.println(compilationUnit.prettyprint());
//        prettyPrinter.calculate(element.getPosition().getCompilationUnit(), toPrint);

    }

//    public static Factory createFactory() {
//        return new FactoryImpl(new DefaultCoreFactory(), new StandardEnvironment());
//    }

}
