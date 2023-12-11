package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

import static work.guigen.knowledge.s04_class_format.constant.MethodAccessFlagConstant.*;

/**
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.6">...</a>
 */
@Slf4j
public class MethodAccessFlagParser {

    @SneakyThrows
    public static void parseMethodAccessFlag(InputStream is) {
        // accessFlags
        int accessFlags = ParserSupport.readU2(is);
        log.info("accessFlags:\t" + accessFlags);
        log.info("Access Flags: ");
        if ((accessFlags & ACC_PUBLIC) != 0) {
            log.info("ACC_PUBLIC ");
        }
        if ((accessFlags & ACC_PRIVATE) != 0) {
            log.info("ACC_PRIVATE ");
        }
        if ((accessFlags & ACC_PROTECTED) != 0) {
            log.info("ACC_PROTECTED ");
        }
        if ((accessFlags & ACC_STATIC) != 0) {
            log.info("ACC_STATIC ");
        }
        if ((accessFlags & ACC_FINAL) != 0) {
            log.info("ACC_FINAL ");
        }
        if ((accessFlags & ACC_SYNCHRONIZED) != 0) {
            log.info("ACC_SYNCHRONIZED ");
        }
        if ((accessFlags & ACC_BRIDGE) != 0) {
            log.info("ACC_BRIDGE ");
        }
        if ((accessFlags & ACC_VARARGS) != 0) {
            log.info("ACC_VARARGS ");
        }
        if ((accessFlags & ACC_NATIVE) != 0) {
            log.info("ACC_NATIVE ");
        }
        if ((accessFlags & ACC_ABSTRACT) != 0) {
            log.info("ACC_ABSTRACT ");
        }
        if ((accessFlags & ACC_STRICT) != 0) {
            log.info("ACC_STRICT ");
        }
        if ((accessFlags & ACC_SYNTHETIC) != 0) {
            log.info("ACC_SYNTHETIC ");
        }
    }

}
