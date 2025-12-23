package br.feevale.producer.util;

import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class RabbitMQUtil {

    public static Connection connectWithRetry(String host, String username, String password, int maxRetries, int delayMillis) {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        factory.setUsername(username);
        factory.setPassword(password);

        int attempt = 0;
        while (attempt < maxRetries) {
            try {
                return factory.newConnection();
            } catch (IOException | TimeoutException e) {
                attempt++;
                System.out.println("Tentativa " + attempt + " falhou. Aguardando RabbitMQ...");

                try {
                    Thread.sleep(delayMillis);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Thread interrompida durante retry", ie);
                }
            }
        }

        throw new RuntimeException("Não foi possível conectar ao RabbitMQ após " + maxRetries + " tentativas.");
    }

}
