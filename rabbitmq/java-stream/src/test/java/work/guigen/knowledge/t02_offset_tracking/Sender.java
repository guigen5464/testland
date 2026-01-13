package work.guigen.knowledge.t02_offset_tracking;

import com.rabbitmq.stream.ByteCapacity;
import com.rabbitmq.stream.Environment;
import com.rabbitmq.stream.Producer;
import work.guigen.knowledge.RabbitMQConstants;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * 需要rabbitmq启用插件，详见README.md
 * <p>
 * offset-tracking。允许消费者在重启后，从上次处理的位置继续处理消息
 */
public class Sender {
    public static void main(String[] args) throws InterruptedException {
        try (Environment environment = Environment.builder()
                .username(RabbitMQConstants.USERNAME)
                .password(RabbitMQConstants.PASSWORD)
                .virtualHost(RabbitMQConstants.VHOST)
                .host(RabbitMQConstants.HOST)
                .build()) {
            String stream = "stream-offset-tracking-java";
            environment.streamCreator()
                    .stream(stream)
                    .maxLengthBytes(ByteCapacity.GB(1))
                    .create();

            // publishing code to come
            Producer producer = environment.producerBuilder()
                    .stream(stream)
                    .build();

            int messageCount = 100;
            CountDownLatch confirmedLatch = new CountDownLatch(messageCount);
            System.out.printf("Publishing %d messages%n", messageCount);
            IntStream.range(0, messageCount).forEach(i -> {
                String body = i == messageCount - 1 ? "marker" : "hello";
                producer.send(producer.messageBuilder()
                                .addData(body.getBytes(UTF_8))
                                .build(),
                        ctx -> {
                            if (ctx.isConfirmed()) {
                                confirmedLatch.countDown();
                            }
                        }
                );
            });

            boolean completed = confirmedLatch.await(60, TimeUnit.SECONDS);
            System.out.printf("Messages confirmed: %b.%n", completed);
        }
    }

}
