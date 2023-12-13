package work.guigen.knowledge.s04_class_format.constant;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.s04_class_format.code_generate.Instruction;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * 直接从html文档里面截取。一个一个复制太花费时间了。
 */
public class CodeOperationConstantHelper {
    public static String REGEX = "(.*) =.*\\((.*)\\)";

    public static List<String> specialInstructions = List.of("goto", "instanceof", "return", "new");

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
                        Instruction instruction = Instruction.builder()
                                .mnemonic(mnemonic)
                                .opcode(opcode)
                                .special(special)
                                .build();
                        instructions.add(instruction);
                    }
                }
            }
        }
        System.out.println("\n\n");
        generateConstantCode(instructions);
        generateParseOpcode(instructions);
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
        return "case CodeOperationConstant." + generateMnemonicAlias(instruction) + " -> {}";
    }

    public static String generateMnemonicAlias(Instruction instruction) {
        return instruction.getMnemonic() + (instruction.getSpecial() ? "_alias" : "");
    }


    public static boolean printOriginalMatched = false;
    public static boolean printConstantCode = false;
    public static boolean printCodeAnalysis = true;


    @Test
    public void testContains() {
        System.out.println(specialInstructions.contains("new"));
    }

}
