package work.guigen.knowledge.s04_class_format.constant;

/**
 * field access_flags
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.5">...</a>
 */
public interface FieldAccessFlagConstant {

    int ACC_PUBLIC = 0x0001;
    int ACC_PRIVATE = 0x0002;
    int ACC_PROTECTED = 0x0004;
    int ACC_STATIC = 0x0008;
    int ACC_FINAL = 0x0010;
    int ACC_VOLATILE = 0x0040;
    int ACC_TRANSIENT = 0x0080;
    int ACC_SYNTHETIC = 0x1000;
    int ACC_ENUM = 0x4000;

} 
