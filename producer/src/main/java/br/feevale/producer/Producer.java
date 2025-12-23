package br.feevale.producer;

import br.feevale.producer.enums.ItemType;
import br.feevale.producer.util.LogUtil;
import br.feevale.producer.util.RabbitMQUtil;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class Producer {

    private static final String QUEUE_NAME = "produtos";

    public static void main(String[] args) {
        final String producerId = System.getenv("PRODUCER_ID");

        try (final var connection = RabbitMQUtil.connectWithRetry("rabbitmq", "guest", "guest", 10, 5000)) {
            final var channel = connection.createChannel();
            channel.queueDeclare(QUEUE_NAME, false, false, false, null);

            while (channel.isOpen()) {
                final var item = ItemType.getRandomQueueType();
                final var message = item.getName() + LogUtil.SEPARATOR + UUID.randomUUID();
                LogUtil.log("[ " + producerId + " ] Produzindo: " + message);

                try {
                    Thread.sleep(item.getProductionTime());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                channel.basicPublish("", QUEUE_NAME, null, message.getBytes(StandardCharsets.UTF_8));
                LogUtil.log("[ " + producerId + " ] Produziu: " + message);
            }
        } catch (Exception e) {
            LogUtil.log(e.getMessage());
        }
    }

}
