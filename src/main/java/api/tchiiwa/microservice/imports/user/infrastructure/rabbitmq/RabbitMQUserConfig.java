package api.tchiiwa.microservice.imports.user.infrastructure.rabbitmq;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class RabbitMQUserConfig {
    @ConfigProperty(name = "rabbitmq.uri")
    String rabbitmqUri;

    @ConfigProperty(name = "rabbitmq.auth.exchange")
    String exchangeName;

    @ConfigProperty(name = "rabbitmq.user.created.queue")
    String queueCreated;

    @ConfigProperty(name = "rabbitmq.user.deleted.queue")
    String queueDeleted;

    private Connection connection;

    void onStart(@Observes StartupEvent init) {
        try {
            ConnectionFactory factory = new ConnectionFactory();

            factory.setUri(rabbitmqUri);
            factory.setAutomaticRecoveryEnabled(true);
            factory.setNetworkRecoveryInterval(5000);

            connection = factory.newConnection();

            try (Channel ch = connection.createChannel()) {
                ch.exchangeDeclare(exchangeName, "topic", true);

                ch.queueDeclare(queueCreated, true, false, false, null);
                ch.queueBind(queueCreated, exchangeName, "auth.user.created");

                ch.queueDeclare(queueDeleted, true, false, false, null);
                ch.queueBind(queueDeleted, exchangeName, "auth.user.deleted");
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao inicializar consumidor RabbitMQ ", e);
        }
    }

    public Connection getConnection() {
        return connection;
    }

    @PreDestroy
    void shutDown() {
        try {
            if (connection != null) {
                connection.close();
            }

        } catch (Exception ignored) {

        }
    }
}
