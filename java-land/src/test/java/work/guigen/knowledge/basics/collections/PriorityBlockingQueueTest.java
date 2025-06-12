package work.guigen.knowledge.basics.collections;

import org.junit.jupiter.api.Test;

import java.util.concurrent.PriorityBlockingQueue;

public class PriorityBlockingQueueTest {

    @Test
    public void test() {
        PriorityBlockingQueue<Integer> queue = new PriorityBlockingQueue<>();
        queue.put(3);
        queue.put(6);
        queue.put(4);
        queue.put(2);
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());

    }

}
