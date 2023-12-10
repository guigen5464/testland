package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.constant.PoolTagConstant;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

/**
 * constant pool
 */
public class CpInfoParser {

    @SneakyThrows
    public static void parseCpInfo(InputStream is, int constantPoolCount) {
        for (int i = 0; i < constantPoolCount - 1; i++) {
            int tag = is.read();
            System.out.println("tag:\t" + tag);
            switch (tag) {
                case PoolTagConstant.CONSTANT_CLASS -> parseConstantClass(is);
                case PoolTagConstant.CONSTANT_UTF8 -> parseConstantUtf8(is);
                case PoolTagConstant.CONSTANT_FIELD_REF,
                        PoolTagConstant.CONSTANT_METHOD_REF,
                        PoolTagConstant.CONSTANT_INTERFACE_METHOD_REF ->
                        parseConstantFieldMethodInterfaceMethodRef(tag, is);
                case PoolTagConstant.CONSTANT_NAME_AND_TYPE -> parseConstantNameAndType(is);
                case PoolTagConstant.CONSTANT_DYNAMIC,
                        PoolTagConstant.CONSTANT_INVOKE_DYNAMIC -> parseConstantDynamicAndInvokeDynamic(tag, is);
                case PoolTagConstant.CONSTANT_METHOD_HANDLE -> parseConstantMethodHandle(is);
                case PoolTagConstant.CONSTANT_STRING -> parseConstantString(is);

            }
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.1">...</a>
     */
    @SneakyThrows
    public static void parseConstantClass(InputStream is) {
        System.out.println("解析: Constant Class");
        // name index
        int nameIndex = ParserSupport.readU2(is);
        System.out.println("name index:\t" + nameIndex);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.7">解析UTF8</a>
     */
    @SneakyThrows
    public static void parseConstantUtf8(InputStream is) {
        System.out.println("解析: UTF8");
        // length
        int length = ParserSupport.readU2(is);
        System.out.println("length:\t" + length);
        String content = ParserSupport.readUTF8(is, length);
        System.out.println("content:\t" + content);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.2">...</a>
     */
    @SneakyThrows
    public static void parseConstantFieldMethodInterfaceMethodRef(int tag, InputStream is) {
        switch (tag) {
            case PoolTagConstant.CONSTANT_FIELD_REF -> System.out.println("解析: Fieldref_info");
            case PoolTagConstant.CONSTANT_METHOD_REF -> System.out.println("解析: Methodref_info");
            case PoolTagConstant.CONSTANT_INTERFACE_METHOD_REF -> System.out.println("解析: InterfaceMethodref_info");
        }
        // length
        int classIndex = ParserSupport.readU2(is);
        System.out.println("class index:\t" + classIndex);
        // name and type index
        int nameAndTypeIndex = ParserSupport.readU2(is);
        System.out.println("name and type index:\t" + nameAndTypeIndex);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.6">...</a>
     */
    @SneakyThrows
    public static void parseConstantNameAndType(InputStream is) {
        System.out.println("解析: Name and Type");
        // name index
        int nameIndex = ParserSupport.readU2(is);
        System.out.println("name index:\t" + nameIndex);
        // descriptor index
        int descriptorIndex = ParserSupport.readU2(is);
        System.out.println("descriptor index:\t" + descriptorIndex);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.10">...</a>
     */
    @SneakyThrows
    public static void parseConstantDynamicAndInvokeDynamic(int tag, InputStream is) {
        switch (tag) {
            case PoolTagConstant.CONSTANT_DYNAMIC -> System.out.println("解析: Dynamic");
            case PoolTagConstant.CONSTANT_INVOKE_DYNAMIC -> System.out.println("解析: Invoke Dynamic");
        }
        // bootstrap method attr index
        int bootstrapMethodAttrIndex = ParserSupport.readU2(is);
        System.out.println("bootstrap method attr index:\t" + bootstrapMethodAttrIndex);
        // name and type index
        int nameAndTypeIndex = ParserSupport.readU2(is);
        System.out.println("name and type index:\t" + nameAndTypeIndex);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.8">...</a>
     */
    @SneakyThrows
    public static void parseConstantMethodHandle(InputStream is) {
        System.out.println("解析: method handle");
        // reference kind
        int referenceKind = is.read();
        System.out.println("reference kind:\t" + referenceKind);
        // reference index
        int referenceIndex = ParserSupport.readU2(is);
        System.out.println("reference index:\t" + referenceIndex);
        System.out.println();
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.3">...</a>
     */
    @SneakyThrows
    public static void parseConstantString(InputStream is) {
        System.out.println("解析: method handle");
        // string index
        int stringIndex = ParserSupport.readU2(is);
        System.out.println("string index:\t" + stringIndex);
        System.out.println();
    }

}
