package work.guigen.knowledge.s04_class_format;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import work.guigen.knowledge.s04_class_format.entity.JavaVersion;
import work.guigen.knowledge.s04_class_format.entity.JavaVersionShadow;
import work.guigen.knowledge.s04_class_format.parser.*;
import work.guigen.knowledge.s04_class_format.util.JavaVersionSupport;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;
import java.net.URL;

/**
 * class文件格式参考
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html">...</a>
 * 部分解析过程可以参考jmc项目（github，openjdk项目下，可以搜到这个子项目）
 * <p>
 * {@link org.openjdk.jmc.flightrecorder.internal.util.DataInputToolkit#readUnsignedShort(byte[], int) }
 */
public class S01_ClassFileParser {

    @SneakyThrows
    public static void main(String[] args) {
        URL classUrl = S01_ClassFileParser.class.getResource("./mock/MockPerson.class");
        assert classUrl != null;
        System.out.println(classUrl.getFile());
        try (InputStream is = classUrl.openStream()) {
            // magic
            parseMagic(is);
            // minor and major
            parseMinorAndMajor(is);
            // constant pool count
            int constantPoolCount = ParserSupport.readU2(is);
            System.out.println("常量池个数\t:" + constantPoolCount);
            // cp_info[constantPoolCount]
            CpInfoParser.parseCpInfo(is, constantPoolCount);
            ClassAccessFlagParser.parseClassAccessFlag(is);
            parseThisClass(is);
            parseSuperClass(is);
            parseInterfacesCount(is);
            int fieldsCount = parseFieldsCount(is);
            System.out.println();
            for (int i = 0; i < fieldsCount; i++) {
                FieldInfoParser.parseFieldInfo(is);
            }
            int methodsCount = parseMethodsCount(is);
            System.out.println();
            for (int i = 0; i < methodsCount; i++) {
                MethodInfoParser.parseMethodInfo(is);
            }
            // attributes_count
            int attributesCount = parseAttributesCount(is);
            System.out.println();
            for (int i = 0; i < attributesCount; i++) {
                AttributeInfoParser.parseAttributeInfo(is);
            }
        }
    }

    @SneakyThrows
    public static void parseMagic(InputStream is) {
        int magic = ParserSupport.readU4(is);
        Assertions.assertEquals(magic, 0xCAFEBABE);
        System.out.println("magic:\t" + Integer.toHexString(magic));
    }

    @SneakyThrows
    public static void parseMinorAndMajor(InputStream is) {
        // minor
        int minor = ParserSupport.readU2(is);
        System.out.println("minor:\t" + minor);
        // minor
        int major = ParserSupport.readU2(is);
        System.out.println("major:\t" + major);
        // java version
        JavaVersionShadow javaVersionShadow = JavaVersionShadow.builder()
                .major(major).minor(minor).build();
        JavaVersion javaVersion = JavaVersionSupport.parseJavaVersion(javaVersionShadow);
        System.out.println("Java Version:\t" + javaVersion);
    }

    @SneakyThrows
    public static void parseThisClass(InputStream is) {
        // this class
        int thisClass = ParserSupport.readU2(is);
        System.out.println("this class:\t" + thisClass);
    }

    @SneakyThrows
    public static void parseSuperClass(InputStream is) {
        // super class
        int superClass = ParserSupport.readU2(is);
        System.out.println("super class:\t" + superClass);
    }

    @SneakyThrows
    public static void parseInterfacesCount(InputStream is) {
        // interfaces count
        int interfacesCount = ParserSupport.readU2(is);
        System.out.println("interfaces count:\t" + interfacesCount);
    }

    @SneakyThrows
    public static int parseFieldsCount(InputStream is) {
        // fields count
        int fieldsCount = ParserSupport.readU2(is);
        System.out.println("fields count:\t" + fieldsCount);
        return fieldsCount;
    }

    @SneakyThrows
    public static int parseMethodsCount(InputStream is) {
        // methods count
        int methodsCount = ParserSupport.readU2(is);
        System.out.println("methods count:\t" + methodsCount);
        return methodsCount;
    }

    @SneakyThrows
    public static int parseAttributesCount(InputStream is) {
        // attributes_count
        int attributesCount = ParserSupport.readU2(is);
        System.out.println("attributes count:\t" + attributesCount);
        return attributesCount;
    }

}
