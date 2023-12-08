package work.guigen.knowledge.unofficial_jvm;

import java.util.concurrent.atomic.AtomicInteger;

public class CASTest {

    public static void main(String[] args) {
        AtomicInteger ai = new AtomicInteger(123);
        for (int i = 0; i < 10; i++) {
            System.out.println(ai.addAndGet(10));
        }
        ai.getAndSet(15);
        System.out.println(ai);
    }

}
