package org.example.zadanie1.repository.redis;

import org.example.zadanie1.redis.ClientJson;
import org.example.zadanie1.redis.OrderJson;
import org.example.zadanie1.redis.ProductJson;
import org.example.zadanie1.repository.redisRepository.OrderRedisRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderRedisRepositoryTest {
    OrderRedisRepository ordersRepository;
    ClientJson testClient = new ClientJson(1L,"Jan","Kowalski");

    ProductJson testProdukt = new ProductJson(2L,20.99F,1,1,"Adidas","Boots",0F, 0F,42);

    @BeforeEach
    void setUp() {
        ordersRepository = new OrderRedisRepository();
        ordersRepository.clearCashe();
    }

   @AfterEach
    void tearDown() throws Exception {
        ordersRepository.close();
    }

    @Test
    public void createOrderTest(){
        Date date =new Date();
        List<ProductJson> products = new ArrayList<>();
        products.add(testProdukt);

        OrderJson order = new OrderJson(3L,date,"ul.Testowa",testClient,products);
        Assertions.assertTrue(ordersRepository.create(order));
        Assertions.assertEquals(3L,ordersRepository.read(3L).getId());
        Assertions.assertEquals(1,ordersRepository.findAll().size());
    }

    @Test
    public void updateOrderTest(){
        Date date =new Date();
        List<ProductJson> products = new ArrayList<>();
        products.add(testProdukt);

        OrderJson order = new OrderJson(3L,date,"ul.Testowa",testClient,products);
        Assertions.assertTrue(ordersRepository.create(order));
        Assertions.assertEquals(3L,ordersRepository.read(3L).getId());
        Assertions.assertEquals(1,ordersRepository.findAll().size());

        OrderJson orderUpdated = new OrderJson(3L,date,"ul.Zmiana",testClient,products);
        Assertions.assertTrue(ordersRepository.update(orderUpdated));
        Assertions.assertEquals(3L,ordersRepository.read(3L).getId());
        Assertions.assertEquals(1,ordersRepository.findAll().size());
    }

    @Test
    public void deleteOrderTest(){
        Date date =new Date();
        List<ProductJson> products = new ArrayList<>();
        products.add(testProdukt);

        OrderJson order = new OrderJson(3L,date,"ul.Testowa",testClient,products);
        Assertions.assertTrue(ordersRepository.create(order));
        Assertions.assertEquals(3L,ordersRepository.read(3L).getId());
        Assertions.assertEquals(1,ordersRepository.findAll().size());

        Assertions.assertTrue(ordersRepository.delete(3L));
        Assertions.assertEquals(0,ordersRepository.findAll().size());
    }



}
