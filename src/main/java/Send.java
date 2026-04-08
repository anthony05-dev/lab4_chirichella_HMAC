import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.io.File;

public class Send {
    private final static String QUEUE_NAME = "hello";
    private final static String SECRET_KEY = "PizzaSecretKeyIST242";

    public static void main(String[] args) throws Exception {
        Pizza pizza = new Pizza("14 inch", Arrays.asList(Topping.SAUSAGE, Topping.PEPPERONI));

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(pizza);
        String hmacValue = HMACUtil.generateHMAC(json, SECRET_KEY);
        System.out.println("Generated HMAC-SHA256: " + hmacValue);
        String payload = hmacValue + "||" + json;

        // save json
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File("sent_pizza.json"), pizza);
        System.out.println("Saved JSON to sent_pizza.json");

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        // connection
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(QUEUE_NAME, false, false, false, null);
            channel.basicPublish("", QUEUE_NAME, null, payload.getBytes(StandardCharsets.UTF_8));
            System.out.println("Sent JSON: " + json);
            System.out.println("Sent HMAC-SHA256: " + hmacValue);
        }
    }
}