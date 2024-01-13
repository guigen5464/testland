package work.guigen.tool.javacc;

import org.javacc.parser.Main;
import org.junit.jupiter.api.Test;

import java.io.File;

public class JavaCCCreatorTest {
    @Test
    public void create1() throws Exception {
//        del %output_dir% /q
        String shortName = "Example1_3.jj";
        String packageName = "example1_3";

        String output_dir = "./src/test/java/work/guigen/tool/javacc/" + packageName + "/";
        String fileName = "./src/test/javacc/" + shortName;
        // 删除目录
        File outputDirectory = new File(output_dir);
        if (outputDirectory.exists()) {
            outputDirectory.delete();
        }
        String[] args = new String[]{
                "-OUTPUT_DIRECTORY:" + output_dir,
                fileName
        };
        Main.mainProgram(args);
    }

}
