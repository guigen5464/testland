package work.guigen.knowledge.s04_class_format;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.openjdk.jmc.flightrecorder.internal.util.DataInputToolkit;
import work.guigen.knowledge.s04_class_format.entity.JavaVersion;
import work.guigen.knowledge.s04_class_format.entity.JavaVersionShadow;
import work.guigen.knowledge.s04_class_format.util.JavaVersionSupport;

import java.io.InputStream;
import java.net.URL;

/**
 * class文件格式参考
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html">...</a>
 * 部分解析过程可以参考jmc项目（github，openjdk项目下，可以搜到这个子项目）
 */
public class S01_ClassFileParser {

    @SneakyThrows
    public static void main(String[] args) {
        URL classUrl = S01_ClassFileParser.class.getResource("./mock/MockPerson.class");
        assert classUrl != null;
        System.out.println(classUrl.getFile());
        try (InputStream is = classUrl.openStream()) {
            // magic
            byte[] magicBytes = is.readNBytes(4);
            int magic = DataInputToolkit.readInt(magicBytes, 0);
            Assertions.assertEquals(magic, 0xCAFEBABE);
            System.out.println("magic\t:" + 0xCAFEBABE);
            System.out.println("actual\t:" + magic);
            // minor
            byte[] minorBytes = is.readNBytes(2);
            short minor = DataInputToolkit.readShort(minorBytes, 0);
            System.out.println("minor\t:" + minor);
            // minor
            byte[] majorBytes = is.readNBytes(2);
            short major = DataInputToolkit.readShort(majorBytes, 0);
            System.out.println("major\t:" + major);
            // java version
            JavaVersionShadow javaVersionShadow = JavaVersionShadow.builder()
                    .major((int) major).minor((int) minor).build();
            JavaVersion javaVersion = JavaVersionSupport.parseJavaVersion(javaVersionShadow);
            System.out.println("Java Version\t:" + javaVersion);
        }
    }

//    public static void printByteArray(byte[] bytes) {
//        Assert.notNull(bytes, "要打印的byte数组不能为null");
//        Byte[] byteArray = ByteUtil.b2B(bytes);
//        for (Byte b : byteArray) {
//            System.out.println(Integer.toHexString(b));
//        }
//    }

}
