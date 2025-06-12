package work.guigen.knowledge.basics.essential_classes.concurrency;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import work.guigen.knowledge.basics.essential_classes.concurrency.mock.Producer;

/**
 * 有些难理解
 * <a href="https://docs.oracle.com/javase/tutorial/essential/concurrency/guardmeth.html">...</a>
 */
public class NotifyTest {
    @SneakyThrows
    @Test
    public void test() {
        Producer p = new Producer();
        new Thread(p::produce).start();
        Thread.sleep(1000);
        new Thread(p::consume).start();
        Thread.sleep(1000 * 60 * 10);
    }

}
