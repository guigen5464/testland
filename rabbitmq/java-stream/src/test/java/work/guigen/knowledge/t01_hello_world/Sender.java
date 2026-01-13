package work.guigen.knowledge.t01_hello_world;

import com.rabbitmq.stream.ByteCapacity;
import com.rabbitmq.stream.Environment;
import com.rabbitmq.stream.Producer;
import work.guigen.knowledge.RabbitMQConstants;

/**
 * 需要rabbitmq启用插件，详见README.md
 */
public class Sender {
    public static void main(String[] args) {
        Environment environment = Environment.builder()
                .username(RabbitMQConstants.USERNAME)
                .password(RabbitMQConstants.PASSWORD)
                .virtualHost(RabbitMQConstants.VHOST)
                .host(RabbitMQConstants.HOST)
                .build();

        String stream = "hello-java-stream";
        environment.streamCreator().stream(stream).maxLengthBytes(ByteCapacity.GB(5)).create();
        Producer producer = environment.producerBuilder().stream(stream).build();
        producer.send(producer.messageBuilder().addData("Hello, World!".getBytes()).build(), null);
        System.out.println(" [x] 'Hello, World!' message sent");
    }

}
