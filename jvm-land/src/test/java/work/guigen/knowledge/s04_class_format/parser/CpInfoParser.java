package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import work.guigen.knowledge.s04_class_format.constant.PoolTagConstant;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

/**
 * constant pool
 */
@Slf4j
public class CpInfoParser {
    /**
     * 这个可以改成新创建的对象
     */
    public static Object[] constantPool;

    @SneakyThrows
    public static void parseCpInfo(InputStream is, int constantPoolCount) {
        constantPool = new Object[constantPoolCount];
        for (int i = 0; i < constantPoolCount - 1; i++) {
            int tag = is.read();
            log.debug("常量池第" + (i + 1) + "个");
            log.debug("tag:\t" + tag);
            switch (tag) {
                case PoolTagConstant.CONSTANT_CLASS -> parseConstantClass(i, is);
                case PoolTagConstant.CONSTANT_UTF8 -> parseConstantUtf8(i, is);
                case PoolTagConstant.CONSTANT_FIELD_REF,
                        PoolTagConstant.CONSTANT_METHOD_REF,
                        PoolTagConstant.CONSTANT_INTERFACE_METHOD_REF ->
                        parseConstantFieldMethodInterfaceMethodRef(i, is, tag);
                case PoolTagConstant.CONSTANT_NAME_AND_TYPE -> parseConstantNameAndType(i, is);
                case PoolTagConstant.CONSTANT_DYNAMIC,
                        PoolTagConstant.CONSTANT_INVOKE_DYNAMIC -> parseConstantDynamicAndInvokeDynamic(i, is, tag);
                case PoolTagConstant.CONSTANT_METHOD_HANDLE -> parseConstantMethodHandle(i, is);
                case PoolTagConstant.CONSTANT_STRING -> parseConstantString(i, is);

            }
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.1">...</a>
     */
    @SneakyThrows
    public static void parseConstantClass(int i, InputStream is) {
        log.debug("解析: Constant Class");
        // name index
        int nameIndex = ParserSupport.readU2(is);
        log.debug("name index:\t" + nameIndex);
        constantPool[i] = nameIndex;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.7">解析UTF8</a>
     */
    @SneakyThrows
    public static void parseConstantUtf8(int i, InputStream is) {
        log.debug("解析: UTF8");
        // length
        int length = ParserSupport.readU2(is);
        log.debug("length:\t" + length);
        String content = ParserSupport.readUTF8(is, length);
        log.debug("content:\t" + content);
        constantPool[i] = content;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.2">...</a>
     */
    @SneakyThrows
    public static void parseConstantFieldMethodInterfaceMethodRef(int i, InputStream is, int tag) {
        switch (tag) {
            case PoolTagConstant.CONSTANT_FIELD_REF -> log.debug("解析: Fieldref_info");
            case PoolTagConstant.CONSTANT_METHOD_REF -> log.debug("解析: Methodref_info");
            case PoolTagConstant.CONSTANT_INTERFACE_METHOD_REF -> log.debug("解析: InterfaceMethodref_info");
        }
        // length
        int classIndex = ParserSupport.readU2(is);
        log.debug("class index:\t" + classIndex);
        // name and type index
        int nameAndTypeIndex = ParserSupport.readU2(is);
        log.debug("name and type index:\t" + nameAndTypeIndex);
        constantPool[i] = nameAndTypeIndex;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.6">...</a>
     */
    @SneakyThrows
    public static void parseConstantNameAndType(int i, InputStream is) {
        log.debug("解析: Name and Type");
        // name index
        int nameIndex = ParserSupport.readU2(is);
        log.debug("name index:\t" + nameIndex);
        // descriptor index
        int descriptorIndex = ParserSupport.readU2(is);
        log.debug("descriptor index:\t" + descriptorIndex);
        constantPool[i] = descriptorIndex;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.10">...</a>
     */
    @SneakyThrows
    public static void parseConstantDynamicAndInvokeDynamic(int i, InputStream is, int tag) {
        switch (tag) {
            case PoolTagConstant.CONSTANT_DYNAMIC -> log.debug("解析: Dynamic");
            case PoolTagConstant.CONSTANT_INVOKE_DYNAMIC -> log.debug("解析: Invoke Dynamic");
        }
        // bootstrap method attr index
        int bootstrapMethodAttrIndex = ParserSupport.readU2(is);
        log.debug("bootstrap method attr index:\t" + bootstrapMethodAttrIndex);
        // name and type index
        int nameAndTypeIndex = ParserSupport.readU2(is);
        log.debug("name and type index:\t" + nameAndTypeIndex);
        constantPool[i] = nameAndTypeIndex;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.8">...</a>
     */
    @SneakyThrows
    public static void parseConstantMethodHandle(int i, InputStream is) {
        log.debug("解析: method handle");
        // reference kind
        int referenceKind = is.read();
        log.debug("reference kind:\t" + referenceKind);
        // reference index
        int referenceIndex = ParserSupport.readU2(is);
        log.debug("reference index:\t" + referenceIndex);
        constantPool[i] = referenceIndex;
        log.debug("");
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.4.3">...</a>
     */
    @SneakyThrows
    public static void parseConstantString(int i, InputStream is) {
        log.debug("解析: method handle");
        // string index
        int stringIndex = ParserSupport.readU2(is);
        log.debug("string index:\t" + stringIndex);
        constantPool[i] = stringIndex;
        log.debug("");
    }

}
