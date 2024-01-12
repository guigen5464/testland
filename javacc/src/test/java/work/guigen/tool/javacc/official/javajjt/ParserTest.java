package work.guigen.tool.javacc.official.javajjt;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class ParserTest {
    @Test
    public void test3() throws Exception {
        String fileName = "src/test/java/work/guigen/tool/javacc/javajjt/mock/Person.java";
        String outputFileName = "src/test/java/work/guigen/tool/javacc/javajjt/mock/Person.output";

        File file = new File(fileName);
        FileInputStream fileInputStream = new FileInputStream(file);
        ToyParser parser = new ToyParser(fileInputStream, StandardCharsets.UTF_8.name());
        ASTCompilationUnit node = parser.CompilationUnit();
        System.out.println(node);
        PrintWriter ostr = new PrintWriter(new FileWriter(outputFileName));
        node.process(ostr);
        ostr.close();
    }

}
