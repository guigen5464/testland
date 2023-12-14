package work.guigen.knowledge.s04_class_format.parser;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.s04_class_format.constant.CodeOperationConstant;

/**
 * <a href="https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-6.html#jvms-6.2">...</a>
 */
public class CodeParser {
    @Test
    public void testCode() {
        // bb 00 01 59 b7 00 03 b0
        byte[] codes = new byte[]{
                (byte) 0xbb, 0x00, 0x01, 0x59, (byte) 0xb7, 0x00, 0x03, (byte) 0xb0
        };
        parseCode(codes);
    }

    @SneakyThrows
    public static void parseCode(byte[] bytes) {
        int i = 0;
        while (i < bytes.length) {
            int operation = bytes[i] & 0xff;
            switch (operation) {
                case CodeOperationConstant.aaload -> System.out.println("aaload");
                case CodeOperationConstant.aastore -> System.out.println("aastore");
                case CodeOperationConstant.aconst_null -> System.out.println("aconst_null");
                case CodeOperationConstant.aload -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("aload" + " " + param1);
                }
                case CodeOperationConstant.aload_0 -> System.out.println("aload_0");
                case CodeOperationConstant.aload_1 -> System.out.println("aload_1");
                case CodeOperationConstant.aload_2 -> System.out.println("aload_2");
                case CodeOperationConstant.aload_3 -> System.out.println("aload_3");
                case CodeOperationConstant.anewarray -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("anewarray" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.areturn -> System.out.println("areturn");
                case CodeOperationConstant.arraylength -> System.out.println("arraylength");
                case CodeOperationConstant.astore -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("astore" + " " + param1);
                }
                case CodeOperationConstant.astore_0 -> System.out.println("astore_0");
                case CodeOperationConstant.astore_1 -> System.out.println("astore_1");
                case CodeOperationConstant.astore_2 -> System.out.println("astore_2");
                case CodeOperationConstant.astore_3 -> System.out.println("astore_3");
                case CodeOperationConstant.athrow -> System.out.println("athrow");
                case CodeOperationConstant.baload -> System.out.println("baload");
                case CodeOperationConstant.bastore -> System.out.println("bastore");
                case CodeOperationConstant.bipush -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("bipush" + " " + param1);
                }
                case CodeOperationConstant.caload -> System.out.println("caload");
                case CodeOperationConstant.castore -> System.out.println("castore");
                case CodeOperationConstant.checkcast -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("checkcast" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.d2f -> System.out.println("d2f");
                case CodeOperationConstant.d2i -> System.out.println("d2i");
                case CodeOperationConstant.d2l -> System.out.println("d2l");
                case CodeOperationConstant.dadd -> System.out.println("dadd");
                case CodeOperationConstant.daload -> System.out.println("daload");
                case CodeOperationConstant.dastore -> System.out.println("dastore");
                case CodeOperationConstant.dcmpg -> System.out.println("dcmpg");
                case CodeOperationConstant.dcmpl -> System.out.println("dcmpl");
                case CodeOperationConstant.dconst_0 -> System.out.println("dconst_0");
                case CodeOperationConstant.dconst_1 -> System.out.println("dconst_1");
                case CodeOperationConstant.ddiv -> System.out.println("ddiv");
                case CodeOperationConstant.dload -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("dload" + " " + param1);
                }
                case CodeOperationConstant.dload_0 -> System.out.println("dload_0");
                case CodeOperationConstant.dload_1 -> System.out.println("dload_1");
                case CodeOperationConstant.dload_2 -> System.out.println("dload_2");
                case CodeOperationConstant.dload_3 -> System.out.println("dload_3");
                case CodeOperationConstant.dmul -> System.out.println("dmul");
                case CodeOperationConstant.dneg -> System.out.println("dneg");
                case CodeOperationConstant.drem -> System.out.println("drem");
                case CodeOperationConstant.dreturn -> System.out.println("dreturn");
                case CodeOperationConstant.dstore -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("dstore" + " " + param1);
                }
                case CodeOperationConstant.dstore_0 -> System.out.println("dstore_0");
                case CodeOperationConstant.dstore_1 -> System.out.println("dstore_1");
                case CodeOperationConstant.dstore_2 -> System.out.println("dstore_2");
                case CodeOperationConstant.dstore_3 -> System.out.println("dstore_3");
                case CodeOperationConstant.dsub -> System.out.println("dsub");
                case CodeOperationConstant.dup -> System.out.println("dup");
                case CodeOperationConstant.dup_x1 -> System.out.println("dup_x1");
                case CodeOperationConstant.dup_x2 -> System.out.println("dup_x2");
                case CodeOperationConstant.dup2 -> System.out.println("dup2");
                case CodeOperationConstant.dup2_x1 -> System.out.println("dup2_x1");
                case CodeOperationConstant.dup2_x2 -> System.out.println("dup2_x2");
                case CodeOperationConstant.f2d -> System.out.println("f2d");
                case CodeOperationConstant.f2i -> System.out.println("f2i");
                case CodeOperationConstant.f2l -> System.out.println("f2l");
                case CodeOperationConstant.fadd -> System.out.println("fadd");
                case CodeOperationConstant.faload -> System.out.println("faload");
                case CodeOperationConstant.fastore -> System.out.println("fastore");
                case CodeOperationConstant.fcmpg -> System.out.println("fcmpg");
                case CodeOperationConstant.fcmpl -> System.out.println("fcmpl");
                case CodeOperationConstant.fconst_0 -> System.out.println("fconst_0");
                case CodeOperationConstant.fconst_1 -> System.out.println("fconst_1");
                case CodeOperationConstant.fconst_2 -> System.out.println("fconst_2");
                case CodeOperationConstant.fdiv -> System.out.println("fdiv");
                case CodeOperationConstant.fload -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("fload" + " " + param1);
                }
                case CodeOperationConstant.fload_0 -> System.out.println("fload_0");
                case CodeOperationConstant.fload_1 -> System.out.println("fload_1");
                case CodeOperationConstant.fload_2 -> System.out.println("fload_2");
                case CodeOperationConstant.fload_3 -> System.out.println("fload_3");
                case CodeOperationConstant.fmul -> System.out.println("fmul");
                case CodeOperationConstant.fneg -> System.out.println("fneg");
                case CodeOperationConstant.frem -> System.out.println("frem");
                case CodeOperationConstant.freturn -> System.out.println("freturn");
                case CodeOperationConstant.fstore -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("fstore" + " " + param1);
                }
                case CodeOperationConstant.fstore_0 -> System.out.println("fstore_0");
                case CodeOperationConstant.fstore_1 -> System.out.println("fstore_1");
                case CodeOperationConstant.fstore_2 -> System.out.println("fstore_2");
                case CodeOperationConstant.fstore_3 -> System.out.println("fstore_3");
                case CodeOperationConstant.fsub -> System.out.println("fsub");
                case CodeOperationConstant.getfield -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("getfield" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.getstatic -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("getstatic" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.goto_alias -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("goto_alias" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.goto_w -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    i++;
                    int param3 = bytes[i];
                    i++;
                    int param4 = bytes[i];
                    System.out.println("goto_w" + " " + param1 + " " + param2 + " " + param3 + " " + param4);
                }
                case CodeOperationConstant.i2b -> System.out.println("i2b");
                case CodeOperationConstant.i2c -> System.out.println("i2c");
                case CodeOperationConstant.i2d -> System.out.println("i2d");
                case CodeOperationConstant.i2f -> System.out.println("i2f");
                case CodeOperationConstant.i2l -> System.out.println("i2l");
                case CodeOperationConstant.i2s -> System.out.println("i2s");
                case CodeOperationConstant.iadd -> System.out.println("iadd");
                case CodeOperationConstant.iaload -> System.out.println("iaload");
                case CodeOperationConstant.iand -> System.out.println("iand");
                case CodeOperationConstant.iastore -> System.out.println("iastore");
                case CodeOperationConstant.iconst_m1 -> System.out.println("iconst_m1");
                case CodeOperationConstant.iconst_0 -> System.out.println("iconst_0");
                case CodeOperationConstant.iconst_1 -> System.out.println("iconst_1");
                case CodeOperationConstant.iconst_2 -> System.out.println("iconst_2");
                case CodeOperationConstant.iconst_3 -> System.out.println("iconst_3");
                case CodeOperationConstant.iconst_4 -> System.out.println("iconst_4");
                case CodeOperationConstant.iconst_5 -> System.out.println("iconst_5");
                case CodeOperationConstant.idiv -> System.out.println("idiv");
                case CodeOperationConstant.if_acmpeq -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_acmpeq" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_acmpne -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_acmpne" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmpeq -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmpeq" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmpne -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmpne" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmplt -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmplt" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmpge -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmpge" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmpgt -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmpgt" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.if_icmple -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("if_icmple" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifeq -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifeq" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifne -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifne" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.iflt -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("iflt" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifge -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifge" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifgt -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifgt" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifle -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifle" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifnonnull -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifnonnull" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ifnull -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ifnull" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.iinc -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("iinc" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.iload -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("iload" + " " + param1);
                }
                case CodeOperationConstant.iload_0 -> System.out.println("iload_0");
                case CodeOperationConstant.iload_1 -> System.out.println("iload_1");
                case CodeOperationConstant.iload_2 -> System.out.println("iload_2");
                case CodeOperationConstant.iload_3 -> System.out.println("iload_3");
                case CodeOperationConstant.imul -> System.out.println("imul");
                case CodeOperationConstant.ineg -> System.out.println("ineg");
                case CodeOperationConstant.instanceof_alias -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("instanceof_alias" + " " + param1);
                }
                case CodeOperationConstant.invokedynamic -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    i++;
                    int param3 = bytes[i];
                    i++;
                    int param4 = bytes[i];
                    System.out.println("invokedynamic" + " " + param1 + " " + param2 + " " + param3 + " " + param4);
                }
                case CodeOperationConstant.invokeinterface -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    i++;
                    int param3 = bytes[i];
                    i++;
                    int param4 = bytes[i];
                    System.out.println("invokeinterface" + " " + param1 + " " + param2 + " " + param3 + " " + param4);
                }
                case CodeOperationConstant.invokespecial -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("invokespecial" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.invokestatic -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("invokestatic" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.invokevirtual -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("invokevirtual" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ior -> System.out.println("ior");
                case CodeOperationConstant.irem -> System.out.println("irem");
                case CodeOperationConstant.ireturn -> System.out.println("ireturn");
                case CodeOperationConstant.ishl -> System.out.println("ishl");
                case CodeOperationConstant.ishr -> System.out.println("ishr");
                case CodeOperationConstant.istore -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("istore" + " " + param1);
                }
                case CodeOperationConstant.istore_0 -> System.out.println("istore_0");
                case CodeOperationConstant.istore_1 -> System.out.println("istore_1");
                case CodeOperationConstant.istore_2 -> System.out.println("istore_2");
                case CodeOperationConstant.istore_3 -> System.out.println("istore_3");
                case CodeOperationConstant.isub -> System.out.println("isub");
                case CodeOperationConstant.iushr -> System.out.println("iushr");
                case CodeOperationConstant.ixor -> System.out.println("ixor");
                case CodeOperationConstant.jsr -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("jsr" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.jsr_w -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    i++;
                    int param3 = bytes[i];
                    i++;
                    int param4 = bytes[i];
                    System.out.println("jsr_w" + " " + param1 + " " + param2 + " " + param3 + " " + param4);
                }
                case CodeOperationConstant.l2d -> System.out.println("l2d");
                case CodeOperationConstant.l2f -> System.out.println("l2f");
                case CodeOperationConstant.l2i -> System.out.println("l2i");
                case CodeOperationConstant.ladd -> System.out.println("ladd");
                case CodeOperationConstant.laload -> System.out.println("laload");
                case CodeOperationConstant.land -> System.out.println("land");
                case CodeOperationConstant.lastore -> System.out.println("lastore");
                case CodeOperationConstant.lcmp -> System.out.println("lcmp");
                case CodeOperationConstant.lconst_0 -> System.out.println("lconst_0");
                case CodeOperationConstant.lconst_1 -> System.out.println("lconst_1");
                case CodeOperationConstant.ldc -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("ldc" + " " + param1);
                }
                case CodeOperationConstant.ldc_w -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ldc_w" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ldc2_w -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("ldc2_w" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ldiv -> System.out.println("ldiv");
                case CodeOperationConstant.lload -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("lload" + " " + param1);
                }
                case CodeOperationConstant.lload_0 -> System.out.println("lload_0");
                case CodeOperationConstant.lload_1 -> System.out.println("lload_1");
                case CodeOperationConstant.lload_2 -> System.out.println("lload_2");
                case CodeOperationConstant.lload_3 -> System.out.println("lload_3");
                case CodeOperationConstant.lmul -> System.out.println("lmul");
                case CodeOperationConstant.lneg -> System.out.println("lneg");
                case CodeOperationConstant.lookupswitch -> throw new RuntimeException();
                case CodeOperationConstant.lor -> System.out.println("lor");
                case CodeOperationConstant.lrem -> System.out.println("lrem");
                case CodeOperationConstant.lreturn -> System.out.println("lreturn");
                case CodeOperationConstant.lshl -> System.out.println("lshl");
                case CodeOperationConstant.lshr -> System.out.println("lshr");
                case CodeOperationConstant.lstore -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("lstore" + " " + param1);
                }
                case CodeOperationConstant.lstore_0 -> System.out.println("lstore_0");
                case CodeOperationConstant.lstore_1 -> System.out.println("lstore_1");
                case CodeOperationConstant.lstore_2 -> System.out.println("lstore_2");
                case CodeOperationConstant.lstore_3 -> System.out.println("lstore_3");
                case CodeOperationConstant.lsub -> System.out.println("lsub");
                case CodeOperationConstant.lushr -> System.out.println("lushr");
                case CodeOperationConstant.lxor -> System.out.println("lxor");
                case CodeOperationConstant.monitorenter -> System.out.println("monitorenter");
                case CodeOperationConstant.monitorexit -> System.out.println("monitorexit");
                case CodeOperationConstant.multianewarray -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    i++;
                    int param3 = bytes[i];
                    System.out.println("multianewarray" + " " + param1 + " " + param2 + " " + param3);
                }
                case CodeOperationConstant.new_alias -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("new_alias" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.newarray -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("newarray" + " " + param1);
                }
                case CodeOperationConstant.nop -> System.out.println("nop");
                case CodeOperationConstant.pop -> System.out.println("pop");
                case CodeOperationConstant.pop2 -> System.out.println("pop2");
                case CodeOperationConstant.putfield -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("putfield" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.putstatic -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("putstatic" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.ret -> {
                    i++;
                    int param1 = bytes[i];
                    System.out.println("ret" + " " + param1);
                }
                case CodeOperationConstant.return_alias -> System.out.println("return");
                case CodeOperationConstant.saload -> System.out.println("saload");
                case CodeOperationConstant.sastore -> System.out.println("sastore");
                case CodeOperationConstant.sipush -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("sipush" + " " + param1 + " " + param2);
                }
                case CodeOperationConstant.swap -> System.out.println("swap");
                case CodeOperationConstant.tableswitch -> throw new RuntimeException();
                case CodeOperationConstant.wide -> throw new RuntimeException();
            }
            i++;
        }


//        int attributeNameIndex = ParserSupport.readU2(is);
//        System.out.println("attribute name:\t" + attributeNameIndex);

    }

    @Test
    public void testEquals() {
        byte b = (byte) 0xf1;
        int c = b;
        int i = 0xf1;
        System.out.println(b);
        System.out.println(c);
        System.out.println(i);
        System.out.println(c == i);
        c = b & 0xff;
        System.out.println(b);
        System.out.println(c);
        System.out.println(i);
        System.out.println(c == i);
    }

}
