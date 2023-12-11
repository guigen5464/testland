package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

import static work.guigen.knowledge.s04_class_format.constant.ClassAccessFlagConstant.*;

@Slf4j
public class ClassAccessFlagParser {

    @SneakyThrows
    public static void parseClassAccessFlag(InputStream is) {
        // accessFlags
        int accessFlags = ParserSupport.readU2(is);
        log.debug("accessFlags:\t" + accessFlags);
        log.debug("Access Flags: ");
        if ((accessFlags & ACC_PUBLIC) != 0) {
            log.debug("ACC_PUBLIC ");
        }
        if ((accessFlags & ACC_FINAL) != 0) {
            log.debug("ACC_FINAL ");
        }
        if ((accessFlags & ACC_SUPER) != 0) {
            log.debug("ACC_SUPER ");
        }
        if ((accessFlags & ACC_INTERFACE) != 0) {
            log.debug("ACC_INTERFACE ");
        }
        if ((accessFlags & ACC_ABSTRACT) != 0) {
            log.debug("ACC_ABSTRACT ");
        }
        if ((accessFlags & ACC_SYNTHETIC) != 0) {
            log.debug("ACC_SYNTHETIC ");
        }
        if ((accessFlags & ACC_ANNOTATION) != 0) {
            log.debug("ACC_ANNOTATION ");
        }
        if ((accessFlags & ACC_ENUM) != 0) {
            log.debug("ACC_ENUM ");
        }
        if ((accessFlags & ACC_MODULE) != 0) {
            log.debug("ACC_MODULE ");
        }
    }

}
