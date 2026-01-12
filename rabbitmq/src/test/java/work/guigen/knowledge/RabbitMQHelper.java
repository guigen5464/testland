package work.guigen.knowledge;

import com.rabbitmq.client.ConnectionFactory;

public class RabbitMQHelper {
    public static ConnectionFactory createConnectionFactory() {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUsername(RabbitMQConstants.USERNAME);
        factory.setPassword(RabbitMQConstants.PASSWORD);
        factory.setHost(RabbitMQConstants.HOST);
        factory.setVirtualHost(RabbitMQConstants.VHOST);
        return factory;
    }

}
