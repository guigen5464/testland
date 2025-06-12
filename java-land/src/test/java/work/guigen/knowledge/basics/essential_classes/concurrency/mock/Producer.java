package work.guigen.knowledge.basics.essential_classes.concurrency.mock;

import lombok.SneakyThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Producer {
    Integer SLEEP_UPPER_BOUND = 5000;

    public List<String> messages = Collections.synchronizedList(new ArrayList<>());

    @SneakyThrows
    public synchronized void produce() {
        for (int i = 0; i < 10; i++) {
            while (!messages.isEmpty()) {
                System.out.println("生产等待中...");
                wait();
            }
            String message = "随机字符串" + i;
            System.out.println("生产中：" + message);
            Thread.sleep(1000);
            messages.add(message);
            Long sleepTime = (long) new Random().nextInt(SLEEP_UPPER_BOUND);
            System.out.println("生产完毕，" + sleepTime / 1000 + "秒后通知消费");
            Thread.sleep(sleepTime);
            notifyAll();
        }
    }

    @SneakyThrows
    public synchronized void consume() {
        for (int i = 0; i < 10; i++) {
            while (messages.isEmpty()) {
                System.out.println("消费等待中...");
                wait();
            }
            System.out.println("消费中：" + messages.remove(0));
            Thread.sleep(1000);
            Long sleepTime = (long) new Random().nextInt(SLEEP_UPPER_BOUND);
            System.out.println("消费完毕，" + sleepTime / 1000 + "秒后通知生产");
            Thread.sleep(sleepTime);
            notifyAll();
        }
    }

}
