package work.guigen.knowledge.collections;

import org.junit.jupiter.api.Test;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueTest {
    @Test
    public void test() {
        Queue<Integer> queue = new ArrayBlockingQueue<>(10);
        queue.add(3);
        queue.offer(5);
        System.out.println(queue.peek());
    }

}
