package work.guigen.knowledge.s04_class_format.constant;

import lombok.SneakyThrows;
import org.apache.commons.collections4.ListUtils;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.s04_class_format.code_generate.Instruction;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 直接从html文档里面截取。一个一个复制太花费时间了。
 */
public class CodeOperationConstantHelper {
    public static String REGEX = "(.*) =.*\\((.*)\\)";

    public static List<String> specialInstructions = List.of("goto", "instanceof", "return", "new");
    public static List<String> errorInstructions = List.of("lookupswitch", "tableswitch", "wide");
    /**
     * TODO：invokedynamic,invokeinterface？这个暂时没看懂是2个字节或4个字节
     */
    public static List<String> hasParam4Instructions =
            List.of("goto_w", "invokedynamic", "invokeinterface", "jsr_w", "", "", "", "");
    public static List<String> hasParam3Instructions = ListUtils.union(hasParam4Instructions,
            List.of("multianewarray", "", "", "", "", "", ""));
    public static List<String> hasParam2Instructions = ListUtils.union(hasParam3Instructions,
            List.of("anewarray", "checkcast", "getfield", "getstatic", "goto",
                    "if_acmpeq", "if_acmpne", "if_icmpeq", "if_icmpne", "if_icmplt",
                    "if_icmpge", "if_icmpgt", "if_icmple", "ifeq", "ifne",
                    "iflt", "ifge", "ifgt", "ifle", "ifnonnull",
                    "ifnull", "iinc", "invokespecial", "invokestatic", "invokevirtual",
                    "jsr", "ldc_w", "ldc2_w", "new", "putstatic",
                    "sipush", "putfield"));
    public static List<String> hasParam1Instructions = ListUtils.union(hasParam2Instructions,
            List.of("aload", "astore", "bipush", "dload", "dstore",
                    "fload", "fstore", "iload", "instanceof", "istore",
                    "ldc", "lload", "lstore", "newarray", "ret"));

    /**
     * 替换部分字符串
     * <a href="https://www.regular-expressions.info/java.html">...</a>
     * java官方文档
     * <a href="https://docs.oracle.com/javase/tutorial/essential/regex/matcher.html">...</a>
     * <p>
     * 特别词 goto,instanceof,return,new 改为后缀加_alias
     */
    @SneakyThrows
    public static void main(String[] args) {
        String filePath = "/class_format/InstructionSet.text";
        List<Instruction> instructions = new ArrayList<>();
        try (InputStream stream = CodeOperationConstantHelper.class.getResourceAsStream(filePath)) {
            assert stream != null;
            try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream))) {
                String l;
                while ((l = bufferedReader.readLine()) != null) {
                    if (l.matches(REGEX)) {
                        if (printOriginalMatched) {
                            System.out.println(l);
                        }
                        String mnemonic = l.replaceAll(REGEX, "$1");
                        String opcode = l.replaceAll(REGEX, "$2");
                        boolean special = specialInstructions.contains(mnemonic);
                        boolean hasParam1 = hasParam1Instructions.contains(mnemonic);
                        boolean hasParam2 = hasParam2Instructions.contains(mnemonic);
                        boolean hasParam3 = hasParam3Instructions.contains(mnemonic);
                        boolean hasParam4 = hasParam4Instructions.contains(mnemonic);
                        boolean hasError = errorInstructions.contains(mnemonic);
                        Instruction instruction = Instruction.builder()
                                .mnemonic(mnemonic)
                                .opcode(opcode)
                                .special(special)
                                .hasParam1(hasParam1)
                                .hasParam2(hasParam2)
                                .hasParam3(hasParam3)
                                .hasParam4(hasParam4)
                                .error(hasError)
                                .build();
                        instructions.add(instruction);
                    }
                }
            }
        }
        System.out.println("\n\n");
        generateConstantCode(instructions);
        generateParseOpcode(instructions);
        // 单个打印测试
        generateSingleTestParseOpcode(instructions);
    }

    /**
     * 生成{@link work.guigen.knowledge.s04_class_format.constant.CodeOperationConstant }里的代码
     */
    public static void generateConstantCode(List<Instruction> instructions) {
        if (printConstantCode) {
            for (Instruction instruction : instructions) {
                System.out.println(generateSingleConstantCode(instruction));
            }
        }
    }

    public static String generateSingleConstantCode(Instruction instruction) {
        return "int "
                + generateMnemonicAlias(instruction)
                + " = "
                + instruction.getOpcode()
                + ";";
    }

    /**
     * 生成{@link work.guigen.knowledge.s04_class_format.parser.CodeParser }里的代码
     */
    public static void generateParseOpcode(List<Instruction> instructions) {
        if (printCodeAnalysis) {
            for (Instruction instruction : instructions) {
                System.out.println(generateSingleParseOpcode(instruction));
            }
        }
    }


    public static String generateSingleParseOpcode(Instruction instruction) {
        if (instruction.getError()) {
            // TODO：特殊的几个指令，还没处理
            return "case CodeOperationConstant." + generateMnemonicAlias(instruction) + " -> throw new RuntimeException();";
        } else if (!instruction.getHasParam1()) {
            return "case CodeOperationConstant." + generateMnemonicAlias(instruction) + " -> System.out.println(\"" + instruction.getMnemonic() + "\");";
        } else {
            /*
                示例：
                case CodeOperationConstant.anewarray -> {
                    i++;
                    int param1 = bytes[i];
                    i++;
                    int param2 = bytes[i];
                    System.out.println("anewarray" + " " + param1 + " " + param2);
                }
             */
            StringBuilder builder = new StringBuilder();
            builder.append("case CodeOperationConstant.").append(generateMnemonicAlias(instruction)).append(" -> {\n");
            int paramNums = instruction.getHasParam4() ?
                    4 : (instruction.getHasParam3() ?
                    3 : (instruction.getHasParam2() ?
                    2 : 1));
            for (int i = 0; i < paramNums; i++) {
                builder.append("i++;\n");
                builder.append("int param").append(i + 1).append(" = bytes[i];\n");
            }
            builder.append("System.out.println(\"").append(generateMnemonicAlias(instruction)).append("\" ");
            for (int i = 0; i < paramNums; i++) {
                builder.append("+ \" \" + param").append(i + 1).append(" ");
            }
            builder.append(");\n}");
            return builder.toString();
        }
    }

    public static String generateMnemonicAlias(Instruction instruction) {
        return instruction.getMnemonic() + (instruction.getSpecial() ? "_alias" : "");
    }


    /**
     * 生成单个
     */
    public static void generateSingleTestParseOpcode(List<Instruction> instructions) {
        if (printSingleCodeAnalysis) {
            // 单个打印测试
            String mnemonic = "anewarray";
            Optional<Instruction> testInstruction = instructions.stream()
                    .filter(instruction -> mnemonic.equals(instruction.getMnemonic()))
                    .findFirst();
            testInstruction.ifPresent(instruction ->
                    System.out.println(generateSingleParseOpcode(instruction)));
        }
    }


    public static boolean printOriginalMatched = false;
    public static boolean printConstantCode = false;
    public static boolean printCodeAnalysis = true;
    public static boolean printSingleCodeAnalysis = false;


    @Test
    public void testContains() {
        System.out.println(specialInstructions.contains("new"));
    }

}
