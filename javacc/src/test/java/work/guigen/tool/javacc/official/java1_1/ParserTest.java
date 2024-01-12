package work.guigen.tool.javacc.official.java1_1;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

public class ParserTest {
    @Test
    public void test3() throws Exception {
        String fileName = "src/test/java/work/guigen/tool/javacc/java1_1/mock/Person.java";

        File file = new File(fileName);
        FileInputStream fileInputStream = new FileInputStream(file);
        JavaParser parser = new JavaParser(fileInputStream, StandardCharsets.UTF_8.name());
        Token token = parser.CompilationUnit(fileName);
        System.out.println(parser);
    }

}
