package work.guigen.knowledge.s04_class_format.util;

import lombok.SneakyThrows;
import work.guigen.util.ByteUtils;

import java.io.InputStream;
import java.net.URL;

/**
 * 协助测试的类
 */
public class S01_ClassFileParserSupport {
    static final Integer LINE_BREAK = 25;

    @SneakyThrows
    public static void main(String[] args) {
        URL classUrl = S01_ClassFileParserSupport.class.getResource("../mock/MockPerson.class");
        assert classUrl != null;
        System.out.println(classUrl.getFile());
        int b;
        int count = 0;
        try (InputStream is = classUrl.openStream()) {
            while ((b = is.read()) != -1) {
                System.out.print(ByteUtils.byte2Hex((byte) b) + " ");
                count++;
                if (count % LINE_BREAK == 0) {
                    System.out.println();
                }
            }

        }
    }

}
