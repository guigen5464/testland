package work.guigen.knowledge.t02_offset_tracking;

import com.rabbitmq.stream.ByteCapacity;
import com.rabbitmq.stream.Environment;
import com.rabbitmq.stream.OffsetSpecification;
import work.guigen.knowledge.RabbitMQConstants;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class Receiver {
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
            OffsetSpecification offsetSpecification = OffsetSpecification.first();
            AtomicLong firstOffset = new AtomicLong(-1);
            AtomicLong lastOffset = new AtomicLong(0);
            CountDownLatch consumedLatch = new CountDownLatch(1);
            environment.consumerBuilder()
                    .stream(stream)
                    .offset(offsetSpecification)
                    .messageHandler((ctx, msg) -> {
                        if (firstOffset.compareAndSet(-1, ctx.offset())) {
                            System.out.println("First message received.");
                        }
                        String body = new String(msg.getBodyAsBinary(), StandardCharsets.UTF_8);
                        if ("marker".equals(body)) {
                            lastOffset.set(ctx.offset());
                            ctx.consumer().close();
                            consumedLatch.countDown();
                        }
                    })
                    .build();
            System.out.println("Started consuming...");

            consumedLatch.await(60, TimeUnit.MINUTES);

            System.out.printf("Done consuming, first offset %d, last offset %d.%n",
                    firstOffset.get(), lastOffset.get());
        }

    }
}
