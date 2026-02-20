package org.example.zadanie1.kafka;

import com.mongodb.client.MongoCollection;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.LongDeserializer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.bson.Document;
import org.example.zadanie1.repository.mongoRepository.AbstractMongoRepository;

import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Properties;

public class Consumer extends AbstractMongoRepository<Document> implements Runnable {
    private final KafkaConsumer<Long, String> consumer;
    private final Long consumerId;

    private final MongoCollection<Document> collection;


    public Consumer(Long consumerId) {
        super();
        this.collection = getMongoDatabase().getCollection("consumer_orders");
        this.consumerId = consumerId;
        Properties consumerConfig = new Properties();
        consumerConfig.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, LongDeserializer.class.getName());
        consumerConfig.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        consumerConfig.put(ConsumerConfig.GROUP_ID_CONFIG, Topic.SHOP_GROUP);
        consumerConfig.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "kafka1:9192,kafka2:9292,kafka3:9392");
        consumerConfig.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "false");
        consumerConfig.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        consumerConfig.put(ConsumerConfig.PARTITION_ASSIGNMENT_STRATEGY_CONFIG, "org.apache.kafka.clients.consumer.RoundRobinAssignor");
        consumerConfig.put(ConsumerConfig.SESSION_TIMEOUT_MS_CONFIG, "10000");
        consumerConfig.put(ConsumerConfig.HEARTBEAT_INTERVAL_MS_CONFIG, "2000");

        this.consumer = new KafkaConsumer<>(consumerConfig);
        consumer.subscribe(List.of(Topic.CLIENT_TOPIC));

    }

    @Override
    public void run() {
        try {
            while (true) {
                ConsumerRecords<Long, String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<Long, String> record : records) {
                    System.out.println("Consumer " + consumerId + " record particion: " + record.partition() + " offset: " + record.offset() + " wartość: " + record.value());
                    Document document = Document.parse(record.value()).append("date: ", new Date());
                    collection.insertOne(document);
                    consumer.commitSync();
                }
            }
        } finally {
            consumer.close();
        }
    }

    @Override
    public boolean create(Document obj) {
        return false;
    }

    @Override
    public Document read(long id) {
        return null;
    }

    @Override
    public boolean update(Document obj) {
        return false;
    }

    @Override
    public boolean delete(long id) {
        return false;
    }

    @Override
    public List<Document> findAll() {
        return List.of();
    }
}


