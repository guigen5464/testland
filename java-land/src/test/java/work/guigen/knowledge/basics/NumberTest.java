package work.guigen.knowledge.basics;

import org.junit.jupiter.api.Test;

public class NumberTest {
    @Test
    public void test() {
        Number n = Long.valueOf("1234");
        System.out.println(n.byteValue());
        System.out.println(n.floatValue());
        System.out.println(n.doubleValue());
        System.out.println(n.shortValue());
        System.out.println(n.intValue());
        System.out.println(n.longValue());
    }

}
