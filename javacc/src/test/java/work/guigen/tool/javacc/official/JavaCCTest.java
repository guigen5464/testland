package work.guigen.tool.javacc.official;

import org.javacc.jjdoc.JJDocMain;
import org.javacc.jjdoc.JJDocOptions;
import org.javacc.parser.Main;
import org.junit.jupiter.api.Test;
import work.guigen.tool.javacc.official.java1_5.JavaParser;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

public class JavaCCTest {



    @Test
    public void test2() throws Exception {
        Main.reInitAll();
        JJDocOptions.init();

        File file = new File("src/test/java/work/guigen/tool/javacc/java1_1/mock/Person.java");
//        System.out.println(file.exists());
        FileInputStream fileInputStream = new FileInputStream(file);
//        new BufferedReader(new InputStreamReader(fileInputStream))
//        JavaCCParser parser = new JavaCCParser(fileInputStream, StandardCharsets.UTF_8.name());
//        parser.javacc_input();
//        parser.PackageDeclaration();
//        Token token = parser.token;
        JavaParser parser = new JavaParser(fileInputStream, StandardCharsets.UTF_8.name());
        parser.CompilationUnit();
        System.out.println(parser);

//        new JJTree().root


//        JJDocGlobals.input_file = file.getName();

//        parser.javacc_input();
//        JavaCCParserTokenManager tokenSource = parser.token_source;
//        System.out.println(tokenSource);

//        System.out.println(parser.token);

    }

    @Test
    public void test() throws Exception {
        JJDocMain.mainProgram(new String[]{"-OUTPUT_FILE:" + getJJDocOutputDirectory() + "JavaCC.txt",
                "-TEXT:true", getJJInputDirectory() + "JavaCC.jj"});
    }

    /**
     * @return the documentation output directory name String relative to the root
     */
    public String getJJDocOutputDirectory() {
        return "src/main/resources/text/";
    }

    public String getJJInputDirectory() {
        return "src/main/javacc/";
    }

}
