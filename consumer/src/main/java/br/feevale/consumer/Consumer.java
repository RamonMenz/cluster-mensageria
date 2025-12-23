package br.feevale.consumer;

import br.feevale.consumer.enums.ItemType;
import br.feevale.consumer.util.LogUtil;
import br.feevale.consumer.util.RabbitMQUtil;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;

public class Consumer {

    private static final String QUEUE_NAME = "produtos";

    public static void main(String[] args) {
        final String consumerId = System.getenv("CONSUMER_ID");

        try (final var connection = RabbitMQUtil.connectWithRetry("rabbitmq", "guest", "guest", 10, 5000)) {
            final var channel = connection.createChannel();
            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                final var message = new String(delivery.getBody(), StandardCharsets.UTF_8);
                final var messageItemTypeName = ItemType.fromName(message.split(LogUtil.SEPARATOR)[0]).getName();

                final var desiredItem = ItemType.getRandomQueueType();
                if (!messageItemTypeName.equalsIgnoreCase(desiredItem.getName())) {
                    LogUtil.log("[ " + consumerId + " ] Ignorando: " + messageItemTypeName + " (esperava " + desiredItem.getName() + ")");
                    return;
                }

                LogUtil.log("[ " + consumerId + " ] Consumindo: " + message);

                try {
                    Thread.sleep(desiredItem.getConsumptionTime());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                LogUtil.log("[ " + consumerId + " ] Consumiu: " + message);
            };

            channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
            synchronized (Consumer.class) {
                Consumer.class.wait();
            }
        } catch (Exception e) {
            LogUtil.log(e.getMessage());
        }
    }

}
