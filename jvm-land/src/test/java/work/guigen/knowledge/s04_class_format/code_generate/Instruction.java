package work.guigen.knowledge.s04_class_format.code_generate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 示例
 * aaload = 50 (0x32)
 * aaload是mnemonic，
 * 0x32是opcode
 * 指令无参数，所以value1，value2为空
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Instruction {
    private String mnemonic;
    private String opcode;
    private Boolean hasParam1;
    private Boolean hasParam2;
    private Boolean hasParam3;
    private Boolean hasParam4;
    /**
     * 是不是特殊的操作指令。比如new，不能直接用在代码里面。
     * 在本项目中，特殊的指令统一的处理是在名字后面加上 "_alias"
     */
    private Boolean special;
    private Boolean error;
}
