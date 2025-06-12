package work.guigen.knowledge.basics.essential_classes.concurrency;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

public class ThreadLocalRandomTest {
    @Test
    public void test() {
        int r = ThreadLocalRandom.current().nextInt(4, 77);
        System.out.println(r);
    }

}
