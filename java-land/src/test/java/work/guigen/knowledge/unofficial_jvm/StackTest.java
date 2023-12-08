package work.guigen.knowledge.unofficial_jvm;

import org.junit.jupiter.api.Test;

public class StackTest {
    public static int count = 0;

    /**
     * -Xss128k
     * -Xss256k
     */
    @Test
    public void testStack() {
        try {
            recursion(0L, 1L, 2L);
        } catch (Throwable e) {
            System.out.println("递归次数：" + count);
            e.printStackTrace();
        }
    }

    public void recursion(long a, long b, long c) {
        int m = 1;
        int n = 2;
        int o = 3;
        int p = 4;
        int q = 5;
        int u = 6;
        int v = 7;
        count++;
        recursion(a, b, b);
    }

}
