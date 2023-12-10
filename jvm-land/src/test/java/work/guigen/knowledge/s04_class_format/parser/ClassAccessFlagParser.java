package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

import static work.guigen.knowledge.s04_class_format.constant.ClassAccessFlagConstant.*;

public class ClassAccessFlagParser {

    @SneakyThrows
    public static void parseClassAccessFlag(InputStream is) {
        // accessFlags
        int accessFlags = ParserSupport.readU2(is);
        System.out.println("accessFlags:\t" + accessFlags);
        System.out.println("Access Flags: ");
        if ((accessFlags & ACC_PUBLIC) != 0) {
            System.out.println("ACC_PUBLIC ");
        }
        if ((accessFlags & ACC_FINAL) != 0) {
            System.out.println("ACC_FINAL ");
        }
        if ((accessFlags & ACC_SUPER) != 0) {
            System.out.println("ACC_SUPER ");
        }
        if ((accessFlags & ACC_INTERFACE) != 0) {
            System.out.println("ACC_INTERFACE ");
        }
        if ((accessFlags & ACC_ABSTRACT) != 0) {
            System.out.println("ACC_ABSTRACT ");
        }
        if ((accessFlags & ACC_SYNTHETIC) != 0) {
            System.out.println("ACC_SYNTHETIC ");
        }
        if ((accessFlags & ACC_ANNOTATION) != 0) {
            System.out.println("ACC_ANNOTATION ");
        }
        if ((accessFlags & ACC_ENUM) != 0) {
            System.out.println("ACC_ENUM ");
        }
        if ((accessFlags & ACC_MODULE) != 0) {
            System.out.println("ACC_MODULE ");
        }
    }

}
