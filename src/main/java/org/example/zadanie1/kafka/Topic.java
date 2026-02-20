package org.example.zadanie1.kafka;

import org.apache.kafka.clients.admin.*;
import org.apache.kafka.common.KafkaFuture;


import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutionException;



public class Topic {
    public static final String CLIENT_TOPIC = "sale";
    public static final String SHOP_GROUP = "shop-group";

    public void createTopic() throws InterruptedException  {
        Properties properties = new Properties();
        properties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka1:9192,kafka2:9292,kafka3:9392");
        int partitionsNumber = 3;
        short replicationFactor = 3;
        try (Admin admin = Admin.create(properties)) {
            NewTopic newTopic = new NewTopic(CLIENT_TOPIC, partitionsNumber, replicationFactor);
            CreateTopicsOptions options = new CreateTopicsOptions()
                    .timeoutMs(1000)
                    .validateOnly(false)
                    .retryOnQuotaViolation(true);
            CreateTopicsResult result = admin.createTopics(List.of(newTopic), options);
            KafkaFuture<Void> futureResult = result.values().get(CLIENT_TOPIC);
            futureResult.get();
            System.out.println("Successfully created topic: " + CLIENT_TOPIC);
        }
        catch (ExecutionException e) {
            System.out.println("Error creating topic: "+ e.getCause());
        }
    }

}
