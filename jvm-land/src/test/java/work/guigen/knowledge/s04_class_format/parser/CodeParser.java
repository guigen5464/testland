package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.constant.CodeOperationConstant;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

/**
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-6.html#jvms-6.2">...</a>
 */
public class CodeParser {

    @SneakyThrows
    public static void parseCode(InputStream is) {
        int operation = ParserSupport.readU1(is);
        switch (operation) {
            case CodeOperationConstant.aaload -> {}
        }

        int attributeNameIndex = ParserSupport.readU2(is);
        System.out.println("attribute name:\t" + attributeNameIndex);

    }

}
