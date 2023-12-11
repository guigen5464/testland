package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;
import work.guigen.util.ByteUtil;

import java.io.InputStream;

/**
 * 属性查找
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7-300">...</a>
 * 方法
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.6">...</a>
 */
public class AttributeInfoParser {

    @SneakyThrows
    public static void parseAttributeInfo(InputStream is) {
        int attributeNameIndex = ParserSupport.readU2(is);
        int attributeLength = ParserSupport.readU4(is);
        // 解析属性
        Object attribute = CpInfoParser.constantPool[attributeNameIndex - 1];
        System.out.println("attributeNameIndex:\t" + attributeNameIndex);
        System.out.println("attributeLength:\t" + attributeLength);
        System.out.println("attribute name:\t" + attribute);
        if ("Code".equals(attribute)) {
            parseCodeAttribute(is);
        } else if ("LineNumberTable".equals(attribute)) {
            parseLineNumberTable(is);
        } else if ("LocalVariableTable".equals(attribute)) {
            parseLocalVariableTable(is);
//        } else if ("StackMapTable".equals(attribute)) {
//            parseStackMapTable(is);
        } else {
            // TODO,属性的解析（可能不止包括方法）有问题
            byte[] attributeInfoBytes = ParserSupport.readBytes(is, attributeLength);
            String attributeInfo = new String(attributeInfoBytes);
            System.out.println("attributeInfo:\t" + attributeInfo);
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.3">...</a>
     */
    public static void parseCodeAttribute(InputStream is) {
        // max_stack
        int maxStack = ParserSupport.readU2(is);
        System.out.println("max stack:\t" + maxStack);
        // max_locals
        int maxLocals = ParserSupport.readU2(is);
        System.out.println("max locals:\t" + maxLocals);
        // code_length
        int codeLength = ParserSupport.readU4(is);
        System.out.println("code length:\t" + codeLength);
        // code
        byte[] code = ParserSupport.readBytes(is, codeLength);
        System.out.println("code:\t" + ByteUtil.getPrettyDisplayedString(code));
        // exception_table_length
        int exceptionTableLength = ParserSupport.readU2(is);
        System.out.println("exception table length:\t" + exceptionTableLength);
        // exception_table[exception_table_length]
        if (exceptionTableLength != 0) {
            for (int i = 0; i < exceptionTableLength; i++) {
                parseExceptionTable(is);
            }
        }
        // attributes_count
        int attributesCount = ParserSupport.readU2(is);
        System.out.println("attributes count:\t" + attributesCount);
        for (int i = 0; i < attributesCount; i++) {
            System.out.println("parse child attribute:\t" + i);
            parseAttributeInfo(is);
        }
    }

    public static void parseExceptionTable(InputStream is) {
        // start_pc
        int startPc = ParserSupport.readU2(is);
        System.out.println("start pc:\t" + startPc);
        // end_pc
        int endPc = ParserSupport.readU2(is);
        System.out.println("end pc:\t" + endPc);
        // handler_pc
        int handlerPc = ParserSupport.readU2(is);
        System.out.println("handler pc:\t" + handlerPc);
        // catch_type
        int catchType = ParserSupport.readU2(is);
        System.out.println("catch type:\t" + catchType);
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.12">...</a>
     */
    public static void parseLineNumberTable(InputStream is) {
        // line_number_table_length
        int lineNumberTableLength = ParserSupport.readU2(is);
        System.out.println("line number table length:\t" + lineNumberTableLength);
        for (int i = 0; i < lineNumberTableLength; i++) {
            // start_pc
            int startPc = ParserSupport.readU2(is);
            System.out.println("start pc:\t" + startPc);
            // line_number
            int lineNumber = ParserSupport.readU2(is);
            System.out.println("line number:\t" + lineNumber);
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.13">...</a>
     */
    public static void parseLocalVariableTable(InputStream is) {
        // local_variable_table_length
        int localVariableTableLength = ParserSupport.readU2(is);
        System.out.println("local variable table length:\t" + localVariableTableLength);
        for (int i = 0; i < localVariableTableLength; i++) {
            // start_pc
            int startPc = ParserSupport.readU2(is);
            System.out.println("start pc:\t" + startPc);
            // length
            int length = ParserSupport.readU2(is);
            System.out.println("length:\t" + length);
            // name_index
            int nameIndex = ParserSupport.readU2(is);
            System.out.println("name index:\t" + nameIndex);
            // descriptor_index
            int descriptorIndex = ParserSupport.readU2(is);
            System.out.println("descriptor index:\t" + descriptorIndex);
            // index
            int index = ParserSupport.readU2(is);
            System.out.println("index:\t" + index);
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.4">...</a>
     */
    public static void parseStackMapTable(InputStream is) {
        // number_of_entries
        int numberOfEntries = ParserSupport.readU2(is);
        System.out.println("number of entries:\t" + numberOfEntries);
        for (int i = 0; i < numberOfEntries; i++) {
            // start_pc
            int startPc = ParserSupport.readU2(is);
            System.out.println("start pc:\t" + startPc);
            // length
            int length = ParserSupport.readU2(is);
            System.out.println("length:\t" + length);
            // name_index
            int nameIndex = ParserSupport.readU2(is);
            System.out.println("name index:\t" + nameIndex);
            // descriptor_index
            int descriptorIndex = ParserSupport.readU2(is);
            System.out.println("descriptor index:\t" + descriptorIndex);
            // index
            int index = ParserSupport.readU2(is);
            System.out.println("index:\t" + index);
        }
    }

}
