package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

import static work.guigen.knowledge.s04_class_format.constant.FieldAccessFlagConstant.*;

public class FieldAccessFlagParser {

    @SneakyThrows
    public static void parseFieldAccessFlag(InputStream is) {
        // accessFlags
        int accessFlags = ParserSupport.readU2(is);
        System.out.println("accessFlags:\t" + accessFlags);
        System.out.println("Access Flags: ");
        if ((accessFlags & ACC_PUBLIC) != 0) {
            System.out.println("ACC_PUBLIC ");
        }
        if ((accessFlags & ACC_PRIVATE) != 0) {
            System.out.println("ACC_PRIVATE ");
        }
        if ((accessFlags & ACC_PROTECTED) != 0) {
            System.out.println("ACC_PROTECTED ");
        }
        if ((accessFlags & ACC_STATIC) != 0) {
            System.out.println("ACC_STATIC ");
        }
        if ((accessFlags & ACC_FINAL) != 0) {
            System.out.println("ACC_FINAL ");
        }
        if ((accessFlags & ACC_VOLATILE) != 0) {
            System.out.println("ACC_VOLATILE ");
        }
        if ((accessFlags & ACC_TRANSIENT) != 0) {
            System.out.println("ACC_TRANSIENT ");
        }
        if ((accessFlags & ACC_SYNTHETIC) != 0) {
            System.out.println("ACC_SYNTHETIC ");
        }
        if ((accessFlags & ACC_ENUM) != 0) {
            System.out.println("ACC_ENUM ");
        }
    }

}
