package org.example.zadanie1.kafka;
import java.util.Properties;
import java.util.concurrent.Future;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.LongSerializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.example.zadanie1.data.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.zadanie1.kafka.Topic;

import org.apache.kafka.clients.producer.KafkaProducer;

public class Producer implements AutoCloseable {
    private KafkaProducer<Long, String> producer;
    private Topic topic = new Topic();
    private ObjectMapper objectMapper = new ObjectMapper();

    public Producer() throws InterruptedException {
        topic.createTopic();

        Properties producerConfig = new Properties();
        producerConfig.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, LongSerializer.class.getName());
        producerConfig.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        producerConfig.put(ProducerConfig.CLIENT_ID_CONFIG, "local");
        producerConfig.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka1:9192,kafka2:9292,kafka3:9392");
        producerConfig.put(ProducerConfig.ACKS_CONFIG, "all");
        producerConfig.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
        producer = new KafkaProducer<>(producerConfig);
    }

    public void sentOrder(Order order) {
        try{
        ProducerRecord<Long, String> record = new ProducerRecord<>(Topic.CLIENT_TOPIC,order.getId(),objectMapper.writeValueAsString(new SalesMessage("SkiShop",order)));

        Future<RecordMetadata> result = producer.send(record);
        RecordMetadata recordMetadata = result.get();

        System.out.println("Order sent to partition: " + recordMetadata.partition());

        } catch (Exception e) {
            System.err.println("Error sending order: " + e.getMessage());
        }
    }
    @Override
    public void close() {
        producer.close();
    }
}
