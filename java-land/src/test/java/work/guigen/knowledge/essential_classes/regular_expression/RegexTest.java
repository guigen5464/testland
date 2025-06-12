package work.guigen.knowledge.basics.essential_classes.regular_expression;

import org.junit.jupiter.api.Test;

public class RegexTest {

    /**
     * <a href="https://docs.oracle.com/javase/tutorial/essential/regex/matcher.html">...</a>
     * 替换部分字符串
     * <a href="https://www.regular-expressions.info/java.html">...</a>
     */
    @Test
    public void testMatches() {
        String l = "fmul = 106 (0x6a)";
        String format = "(.*) =.*\\((.*)\\)";
        String replacement = "int $1 = $2;";
        System.out.println(l.replaceAll(format, replacement));
    }

}
