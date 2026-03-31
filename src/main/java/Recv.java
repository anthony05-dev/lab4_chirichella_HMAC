import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class Recv {

    private final static String QUEUE_NAME = "hello";
    // connection

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
    // waiting for message
        System.out.println("Waiting for messages...");

        DeliverCallback callback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received JSON: " + message);

            try {
                ObjectMapper mapper = new ObjectMapper();
                Pizza pizza = mapper.readValue(message, Pizza.class);
    // pizza details
                System.out.println("Pizza Details:");
                System.out.println("Size: " + pizza.getSize());
                System.out.println("Toppings: " + pizza.getToppings());
                System.out.println("Price: $" + pizza.getPrice());

                mapper.writerWithDefaultPrettyPrinter().writeValue(new File("received_pizza.json"), pizza);
                System.out.println("Saved JSON to received_pizza.json");
    // error catch
            } catch (Exception e) {
                System.err.println("Error deserializing JSON: " + e.getMessage());
            }
        };

        channel.basicConsume(QUEUE_NAME, true, callback, consumerTag -> { });

        Thread.currentThread().join();
    }
}