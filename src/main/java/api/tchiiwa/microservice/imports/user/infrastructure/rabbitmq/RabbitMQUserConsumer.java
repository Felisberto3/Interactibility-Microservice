package api.tchiiwa.microservice.imports.user.infrastructure.rabbitmq;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.TimeoutException;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import api.tchiiwa.microservice.imports.user.application.services.UserService;
import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.stream.JsonParser;

@ApplicationScoped
public class RabbitMQUserConsumer {
    @Inject
    UserService userService;

    @ConfigProperty(name = "rabbitmq.uri")
    String rabbitmqUri;

    @ConfigProperty(name = "rabbitmq.user.created.queue")
    String queueCreated;

    @ConfigProperty(name = "rabbitmq.user.deleted.queue")
    String queueDeleted;

    private Connection connection;
    private Channel channel;

    void onStart(@Observes StartupEvent ev) {
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setUri(rabbitmqUri);
            connection = factory.newConnection();
            channel = connection.createChannel();

            consumeQueue(queueCreated, "auth.user.created");
            consumeQueue(queueDeleted, "auth.user.deleted");

        } catch (Exception e) {
            // TODO: handle exception
            // e.printStackTrace();
            System.err.println("Erro detetado: " + e);
        }
    }

    private void consumeQueue(String queueName, String routingKey) throws IOException {
        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String messageJson = new String(delivery.getBody(), StandardCharsets.UTF_8);
            JsonParser parser = Json.createParser(new StringReader(messageJson));

            parser.next();

            JsonObject messageObject = parser.getObject();

            String uuid = messageObject.getString("uuid");
            System.out.println("Passou por aqui: " + uuid);
            try {
                if (routingKey.equals("auth.user.created")) {
                    this.userService.create(UUID.fromString(uuid));
                }
                if (routingKey.equals("auth.user.deleted")) {
                    this.userService.deleteUser(UUID.fromString(uuid));
                }

            } catch (IllegalArgumentException e) {
                System.err.println("UUID inválido recebido: " + uuid);
            }

        };
        channel.basicConsume(queueName, true, deliverCallback, consumeTag -> {
        });

    }

    void onStop(@Observes ShutdownEvent ev) {
        try {
            if (channel != null && channel.isOpen())
                channel.close();

            if (connection != null && connection.isOpen())
                connection.close();

        } catch (IOException | TimeoutException e) {
            e.printStackTrace();
        }
    }

}
