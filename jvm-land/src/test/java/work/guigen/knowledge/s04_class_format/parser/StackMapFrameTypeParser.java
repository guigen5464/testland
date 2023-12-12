package work.guigen.knowledge.s04_class_format.parser;

import work.guigen.knowledge.s04_class_format.util.ParserSupport;

import java.io.InputStream;

/**
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.4">...</a>
 */
public class StackMapFrameTypeParser {

    public static void parseStackMapFrame(InputStream is) {
        // frame_type
        int frameType = ParserSupport.readU1(is);
        if (frameType >= 0 && frameType <= 63) {
            printFrameType(frameType, "same_frame");
        } else if (frameType >= 64 && frameType <= 127) {
            printFrameType(frameType, "same_locals_1_stack_item_frame");
            parseVerificationTypeInfo(is);
        } else if (frameType == 247) {
            printFrameType(frameType, "same_locals_1_stack_item_frame_extended");
            parseOffsetDelta(is);
            parseVerificationTypeInfo(is);
        } else if (frameType >= 248 && frameType <= 250) {
            printFrameType(frameType, "chop_frame");
            parseOffsetDelta(is);
        } else if (frameType == 251) {
            printFrameType(frameType, "same_frame_extended");
            parseOffsetDelta(is);
        } else if (frameType >= 252 && frameType <= 254) {
            printFrameType(frameType, "append_frame");
            parseOffsetDelta(is);
            for (int i = 0; i < frameType - 251; i++) {
                parseVerificationTypeInfo(is);
            }
        } else if (frameType == 255) {
            printFrameType(frameType, "full_frame");
            parseOffsetDelta(is);
            // number_of_locals
            int numberOfLocals = ParserSupport.readU2(is);
            System.out.println("number of locals:\t" + numberOfLocals);
            for (int i = 0; i < numberOfLocals; i++) {
                parseVerificationTypeInfo(is);
            }
            // number_of_stack_items
            int numberOfStackItems = ParserSupport.readU2(is);
            System.out.println("number of stack items:\t" + numberOfStackItems);
            for (int i = 0; i < numberOfStackItems; i++) {
                parseVerificationTypeInfo(is);
            }
        } else {
            throw new RuntimeException("异常的frame type:" + frameType);
        }
    }

    public static void printFrameType(int frameType, String frameTypeDisplay) {
        System.out.println("frame type:\t" + frameType + "," + frameTypeDisplay);
    }

    public static void parseVerificationTypeInfo(InputStream is) {
        // tag
        int tag = ParserSupport.readU1(is);
        if (tag == 0) {
            System.out.println("tag:\t" + tag + ",Top_variable_info");
        } else if (tag == 1) {
            System.out.println("tag:\t" + tag + ",Integer_variable_info");
        } else if (tag == 2) {
            System.out.println("tag:\t" + tag + ",Float_variable_info");
        } else if (tag == 5) {
            System.out.println("tag:\t" + tag + ",Null_variable_info");
        } else if (tag == 6) {
            System.out.println("tag:\t" + tag + ",UninitializedThis_variable_info");
        } else if (tag == 7) {
            System.out.println("tag:\t" + tag + ",Object_variable_info");
            // cpool_index
            int cpoolIndex = ParserSupport.readU2(is);
            System.out.println("cpool index:\t" + cpoolIndex);
        } else if (tag == 8) {
            System.out.println("tag:\t" + tag + ",Uninitialized_variable_info");
            // offset
            int offset = ParserSupport.readU2(is);
            System.out.println("offset:\t" + offset);
        } else if (tag == 4) {
            System.out.println("tag:\t" + tag + ",Long_variable_info");
        } else if (tag == 3) {
            System.out.println("tag:\t" + tag + ",Double_variable_info");
        }
    }

    public static void parseOffsetDelta(InputStream is) {
        // offset_delta
        int offsetDelta = ParserSupport.readU2(is);
        System.out.println("offset delta:\t" + offsetDelta);
    }

}
