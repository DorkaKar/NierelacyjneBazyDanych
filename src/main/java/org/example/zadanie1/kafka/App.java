package org.example.zadanie1.kafka;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.LongDeserializer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.example.zadanie1.data.Boots;
import org.example.zadanie1.data.Order;
import org.example.zadanie1.data.Ski;
import org.example.zadanie1.managers.ClientManager;
import org.example.zadanie1.managers.OrderManager;
import org.example.zadanie1.managers.ProductManager;
import org.example.zadanie1.mapper.ClientMapper;
import org.example.zadanie1.mapper.OrderMapper;
import org.example.zadanie1.mapper.ProductMapper;
import org.example.zadanie1.mongoDB.OrderMGD;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

public class App {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Consumer(1L));
        Thread t2 = new Thread(new Consumer(2L));

        t1.start();
        t2.start();
    }
}



