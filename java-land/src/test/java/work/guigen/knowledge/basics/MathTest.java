package work.guigen.knowledge.basics;

import org.junit.jupiter.api.Test;

public class MathTest {
    @Test
    public void test() {
        System.out.println(Math.cos(123));
        System.out.println(Math.nextUp(3.5));
        System.out.println(Math.ceil(3.5));
        System.out.println(Integer.valueOf(1).equals(Long.valueOf(1)));
    }

}
