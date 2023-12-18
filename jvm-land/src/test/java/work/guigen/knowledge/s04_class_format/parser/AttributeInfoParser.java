package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import work.guigen.knowledge.s04_class_format.util.ParserSupport;
import work.guigen.util.ByteUtils;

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
        } else if ("StackMapTable".equals(attribute)) {
            parseStackMapTable(is);
        } else if ("SourceFile".equals(attribute)) {
            parseSourceFile(is);
        } else if ("NestMembers".equals(attribute)) {
            parseNestMembers(is);
        } else if ("BootstrapMethods".equals(attribute)) {
            parseBootstrapMethods(is);
        } else if ("InnerClasses".equals(attribute)) {
            parseInnerClasses(is);
        } else {
            // TODO,属性的解析（可能不止包括方法）有问题
            byte[] attributeInfoBytes = ParserSupport.readBytes(is, attributeLength);
            String attributeInfo = new String(attributeInfoBytes);
            System.out.println("attributeInfo:\t" + attributeInfo);
            throw new RuntimeException("这部分代码没写");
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
        System.out.println("code:\t" + ByteUtils.getPrettyDisplayedString(code));
        CodeParser.parseCode(code);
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
            StackMapFrameTypeParser.parseStackMapFrame(is);
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.10">...</a>
     */
    public static void parseSourceFile(InputStream is) {
        // sourcefile_index
        int sourceFileIndex = ParserSupport.readU2(is);
        System.out.println("source file index:\t" + sourceFileIndex);
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.29">...</a>
     */
    public static void parseNestMembers(InputStream is) {
        // number_of_classes
        int numberOfClasses = ParserSupport.readU2(is);
        System.out.println("number of classes:\t" + numberOfClasses);
        for (int i = 0; i < numberOfClasses; i++) {
            // classIndex
            int classIndex = ParserSupport.readU2(is);
            System.out.println("classIndex:\t" + classIndex);
            System.out.println("class:\t" + CpInfoParser.constantPool[classIndex]);
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.23">...</a>
     */
    public static void parseBootstrapMethods(InputStream is) {
        // num_bootstrap_methods
        int numBootstrapMethods = ParserSupport.readU2(is);
        System.out.println("num bootstrap methods:\t" + numBootstrapMethods);
        for (int i = 0; i < numBootstrapMethods; i++) {
            // bootstrap_method_ref
            int bootstrapMethodRef = ParserSupport.readU2(is);
            System.out.println("bootstrap method ref:\t" + bootstrapMethodRef);
            // num_bootstrap_arguments
            int numBootstrapArguments = ParserSupport.readU2(is);
            System.out.println("num bootstrap arguments:\t" + numBootstrapArguments);
            for (int j = 0; j < numBootstrapArguments; j++) {
                // bootstrap_arguments
                int bootstrapArguments = ParserSupport.readU2(is);
                System.out.println("bootstrap arguments:\t" + bootstrapArguments);
            }
        }
    }

    /**
     * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.6">...</a>
     */
    public static void parseInnerClasses(InputStream is) {
        // number_of_classes
        int numberOfClasses = ParserSupport.readU2(is);
        System.out.println("number of classes:\t" + numberOfClasses);
        for (int i = 0; i < numberOfClasses; i++) {
            // inner_class_info_index
            int innerClassInfoIndex = ParserSupport.readU2(is);
            System.out.println("inner class info index:\t" + innerClassInfoIndex);
            System.out.println("inner class:\t" + CpInfoParser.constantPool[innerClassInfoIndex]);
            // outer_class_info_index
            int outerClassInfoIndex = ParserSupport.readU2(is);
            System.out.println("outer class info index:\t" + outerClassInfoIndex);
            System.out.println("outer class:\t" + CpInfoParser.constantPool[outerClassInfoIndex]);
            // inner_name_index
            int innerNameIndex = ParserSupport.readU2(is);
            System.out.println("inner name index:\t" + innerNameIndex);
            // inner_class_access_flags
            int innerClassAccessFlags = ParserSupport.readU2(is);
            System.out.println("inner class access flags:\t" + innerClassAccessFlags);
        }
    }

}
