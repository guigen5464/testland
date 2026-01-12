package work.guigen.knowledge;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class Send {

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = RabbitMQHelper.createConnectionFactory();
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(RabbitMQConstants.QUEUE_NAME, false, false, false, null);
            String message = "Hello World!";
            channel.basicPublish("", RabbitMQConstants.QUEUE_NAME, null, message.getBytes());
            System.out.println(" [x] Sent '" + message + "'");
        }

    }
}