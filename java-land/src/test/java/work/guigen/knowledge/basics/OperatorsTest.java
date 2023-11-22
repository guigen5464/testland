package work.guigen.knowledge.basics;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OperatorsTest {
    @Test
    public void test() {
        int i = 3;
        System.out.println(i++);
        System.out.println(++i);
        System.out.println(i * 3);
    }

    @Test
    public void test2() {
        int i = 3;
        int j = 5;
        int k = i++ + ++j;
        System.out.println(k);
        k = i++ * ++j;
        System.out.println(k);
        Assertions.assertEquals(28, k);
    }

}
