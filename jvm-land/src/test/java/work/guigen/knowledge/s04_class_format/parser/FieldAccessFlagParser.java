package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

import static work.guigen.knowledge.s04_class_format.constant.FieldAccessFlagConstant.*;

@Slf4j
public class FieldAccessFlagParser {

    @SneakyThrows
    public static void parseFieldAccessFlag(InputStream is) {
        // accessFlags
        int accessFlags = ParserSupport.readU2(is);
        log.debug("accessFlags:\t" + accessFlags);
        log.debug("Access Flags: ");
        if ((accessFlags & ACC_PUBLIC) != 0) {
            log.debug("ACC_PUBLIC ");
        }
        if ((accessFlags & ACC_PRIVATE) != 0) {
            log.debug("ACC_PRIVATE ");
        }
        if ((accessFlags & ACC_PROTECTED) != 0) {
            log.debug("ACC_PROTECTED ");
        }
        if ((accessFlags & ACC_STATIC) != 0) {
            log.debug("ACC_STATIC ");
        }
        if ((accessFlags & ACC_FINAL) != 0) {
            log.debug("ACC_FINAL ");
        }
        if ((accessFlags & ACC_VOLATILE) != 0) {
            log.debug("ACC_VOLATILE ");
        }
        if ((accessFlags & ACC_TRANSIENT) != 0) {
            log.debug("ACC_TRANSIENT ");
        }
        if ((accessFlags & ACC_SYNTHETIC) != 0) {
            log.debug("ACC_SYNTHETIC ");
        }
        if ((accessFlags & ACC_ENUM) != 0) {
            log.debug("ACC_ENUM ");
        }
    }

}
