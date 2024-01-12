package work.guigen.tool.javacc.official.javavt;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

public class ParserTest {
    @Test
    public void test3() throws Exception {
        String fileName = "src/test/java/work/guigen/tool/javacc/javajjt/mock/Person.java";
        String outputFileName = "src/test/java/work/guigen/tool/javacc/javajjt/mock/Person.output";

        File file = new File(fileName);
        FileInputStream fileInputStream = new FileInputStream(file);
        JavaParser parser = new JavaParser(fileInputStream, StandardCharsets.UTF_8.name());
        ASTCompilationUnit cu = parser.CompilationUnit();
        JavaParserVisitor visitor = new AddAcceptVisitor(System.out);
        cu.jjtAccept(visitor, null);
        System.out.println(cu);
    }

}
