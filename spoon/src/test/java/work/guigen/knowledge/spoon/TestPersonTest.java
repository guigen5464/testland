package work.guigen.knowledge.spoon;

import lombok.SneakyThrows;
import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.Test;
import spoon.Launcher;
import spoon.reflect.code.CtComment;
import spoon.reflect.declaration.*;
import spoon.support.compiler.VirtualFile;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class TestPersonTest {
    @SneakyThrows
    @Test
    public void testPerson() {
        //
        String fileName = "src/test/java/work/guigen/knowledge/spoon/mock/TestPerson.java";
        File file = new File(fileName);
        FileInputStream fileInputStream = new FileInputStream(file);
        String content = IOUtils.toString(fileInputStream, StandardCharsets.UTF_8);
        //
        Launcher launcher = new Launcher();
        launcher.addInputResource(new VirtualFile(content, "virtual_file"));
        launcher.buildModel();
        CtCompilationUnit ctCompilationUnit = launcher.getFactory().CompilationUnit().getMap().get("virtual_file");
        // package
        CtPackage ctPackage = ctCompilationUnit.getDeclaredPackage();
        System.out.println(ctPackage.getQualifiedName());
        // import
        for (CtImport anImport : ctCompilationUnit.getImports()) {
            System.out.println(anImport);
        }
        // type
        if (!ctCompilationUnit.getDeclaredTypes().isEmpty()) {
            CtType<?> ctClass = ctCompilationUnit.getDeclaredTypes().get(0);
            System.out.println(ctClass);
            System.out.println(ctClass.getTypeMembers().get(4).getPosition().getLine());
            System.out.println(ctClass.getTypeMembers().get(4).getPosition().getEndLine());
            // method
            for (CtMethod<?> method : ctClass.getMethods()) {
                System.out.println(method);
                System.out.println(method.getSimpleName());
            }

        }
    }

}
