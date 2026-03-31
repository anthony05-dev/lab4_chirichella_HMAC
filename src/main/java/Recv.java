import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class Recv {

    private final static String QUEUE_NAME = "hello";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        // Connect
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        System.out.println("Waiting for messages...");

        DeliverCallback callback = (consumerTag, delivery) -> {
            System.out.println("DEBUG: callback triggered"); // new
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received JSON: " + message);

            try {
                ObjectMapper mapper = new ObjectMapper();
                Pizza pizza = mapper.readValue(message, Pizza.class);

                System.out.println("Pizza Details:");
                System.out.println("Size: " + pizza.getSize());
                System.out.println("Toppings: " + pizza.getToppings());
                System.out.println("Price: $" + pizza.getPrice());

                // Save received JSON
                mapper.writerWithDefaultPrettyPrinter().writeValue(new File("received_pizza.json"), pizza);
                System.out.println("Saved JSON to received_pizza.json");

            } catch (Exception e) {
                System.err.println("Error deserializing JSON: " + e.getMessage());
            }
        };

        channel.basicConsume(QUEUE_NAME, true, callback, consumerTag ->  // new
                System.out.println("Consumer cancelled: " + consumerTag));   // new
        System.out.println("Consumer registered, waiting...");           // new

        // Keep alive
        Thread.currentThread().join();
    }
}