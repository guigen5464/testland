package work.guigen.knowledge.unofficial_jvm;

import org.junit.jupiter.api.Test;

public class GCTest {
    /**
     * -XX:+PrintGC
     * -XX:+PrintGCDetails
     * -Xlog:gc:./gc.log
     * -XX:+PrintGCDetails -Xlog:gc:./gc.log
     * -Xlog:class+load=info
     */
    @Test
    public void test() {
        for (int i = 0; i < 30000; i++) {
            createNumber();
        }
    }

    public void createNumber() {
        int a = 1;
        for (int i = 0; i < 5000000; i++) {
            a++;
        }
    }

    @Test
    public void test2() {
        System.out.println(Runtime.getRuntime().maxMemory());
        System.out.println(Runtime.getRuntime().freeMemory());
        System.out.println(Runtime.getRuntime().totalMemory());
        System.out.println("-----------");
        System.out.println(Runtime.getRuntime().maxMemory() / 1024 / 1024 + "M");
        System.out.println(Runtime.getRuntime().freeMemory() / 1024 / 1024 + "M");
        System.out.println(Runtime.getRuntime().totalMemory() / 1024 / 1024 + "M");
    }

    /**
     * -Xmx20m -Xms5m
     */
    @Test
    public void test3() {
        System.out.println(Runtime.getRuntime().maxMemory());
        System.out.println(Runtime.getRuntime().freeMemory());
        System.out.println(Runtime.getRuntime().totalMemory());
        System.out.println("-----------");
        byte[] b = new byte[1024 * 1024];
        System.out.println(Runtime.getRuntime().maxMemory());
        System.out.println(Runtime.getRuntime().freeMemory());
        System.out.println(Runtime.getRuntime().totalMemory());
    }

}
