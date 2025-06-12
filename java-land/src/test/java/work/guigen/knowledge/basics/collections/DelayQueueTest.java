package work.guigen.knowledge.basics.collections;

import org.junit.jupiter.api.Test;
import work.guigen.knowledge.basics.collections.mock.ScheduledTask;

import java.util.Date;
import java.util.concurrent.DelayQueue;

public class DelayQueueTest {

    @Test
    public void test() throws InterruptedException {
        DelayQueue<ScheduledTask> queue = new DelayQueue<>();
        Date now = new Date();
        queue.add(new ScheduledTask(now.getTime() + 10 * 1000));
        queue.add(new ScheduledTask(now.getTime() + 6 * 1000));
        queue.add(new ScheduledTask(now.getTime() + 2 * 1000));
        queue.add(new ScheduledTask(now.getTime() + 5 * 1000));

        System.out.println(queue.take());
        System.out.println(queue.take());
        System.out.println(queue.take());
        System.out.println(queue.take());

    }

}
