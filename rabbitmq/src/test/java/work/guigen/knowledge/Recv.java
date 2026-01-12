package work.guigen.knowledge;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

public class Recv {


    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = RabbitMQHelper.createConnectionFactory();

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(RabbitMQConstants.QUEUE_NAME, false, false, false, null);
        System.out.println(" [*] Waiting for messages. To exit press CTRL+C");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Received '" + message + "'");
        };
        channel.basicConsume(RabbitMQConstants.QUEUE_NAME, true, deliverCallback, consumerTag -> {
        });
        // 没关闭connection，比如程序可能不会停
//        channel.close();
//        connection.close();
    }
}