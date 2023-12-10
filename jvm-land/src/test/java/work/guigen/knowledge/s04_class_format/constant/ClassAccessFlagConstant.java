package work.guigen.knowledge.s04_class_format.constant;

/**
 * class access_flags
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.1">...</a>
 */
public interface ClassAccessFlagConstant {

    int ACC_PUBLIC = 0x0001;
    int ACC_FINAL = 0x0010;
    int ACC_SUPER = 0x0020;
    int ACC_INTERFACE = 0x0200;
    int ACC_ABSTRACT = 0x0400;
    int ACC_SYNTHETIC = 0x1000;
    int ACC_ANNOTATION = 0x2000;
    int ACC_ENUM = 0x4000;
    int ACC_MODULE = 0x8000;

} 
