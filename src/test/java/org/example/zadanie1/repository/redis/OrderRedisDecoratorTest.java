package org.example.zadanie1.repository.redis;

import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.redis.OrderJson;
import org.example.zadanie1.repository.OrderRepositoryDecorator;
import org.example.zadanie1.repository.mongoRepository.ClientMgdRepository;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;
import org.example.zadanie1.repository.mongoRepository.ProductMgdRepository;
import org.example.zadanie1.repository.redisRepository.OrderRedisRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderRedisDecoratorTest {
    OrderMgdRepository mongoOrderRepository;
    OrderRepositoryDecorator decoratorRepository;
    OrderRedisRepository redisOrderRepository;

    ClientMgdRepository clientRepository;
    ProductMgdRepository productRepository;

    ClientMGD testClient = new ClientMGD(1L,"Jan","Kowalski");

    ProductMGD testProduct = new ProductMGD(1L, 349.99F, 3, 1, "Salomon", "Boots", 41, 0F, 0F);

    @BeforeEach
    void setUp() throws Exception {
        try(OrderMgdRepository temp = new OrderMgdRepository()){
            temp.getMongoDatabase().getCollection("clients").drop();
            temp.getMongoDatabase().getCollection("products").drop();
            temp.getMongoDatabase().getCollection("orders").drop();
        }catch (Exception e){
            throw new Exception(e.getMessage());
        }
        mongoOrderRepository = new OrderMgdRepository();
        redisOrderRepository = new OrderRedisRepository();
        decoratorRepository = new OrderRepositoryDecorator(redisOrderRepository, mongoOrderRepository);

        clientRepository = new ClientMgdRepository();
        productRepository = new ProductMgdRepository();

        clientRepository.create(testClient);
        productRepository.create(testProduct);
    }

    @AfterEach
    void tearDown() throws Exception {
        decoratorRepository.close();
        redisOrderRepository.clearCashe();

    }

    @Test
    public void createOrderTest(){
        Date date = new Date();
        List<ProductMGD> products = new ArrayList<>();
        products.add(testProduct);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", testClient, products);
        Assertions.assertTrue(decoratorRepository.create(order));

        OrderMGD mgd = mongoOrderRepository.read(order.getId());
        OrderJson redis = redisOrderRepository.read(order.getId());

        Assertions.assertEquals(mgd.getProducts().size(), redis.getProducts().size());
        Assertions.assertEquals(mgd.getId(), redis.getId());
        Assertions.assertEquals(mgd.getDate(), redis.getDate());
        Assertions.assertEquals(mgd.getClient().getName(), redis.getClient().getName());
        Assertions.assertEquals(mgd.getClient().getSurname(), redis.getClient().getSurname());
        Assertions.assertEquals(mgd.getAddress(), redis.getAddress());
    }

    @Test
    public void updateOrderTest(){
        Date date = new Date();
        List<ProductMGD> products = new ArrayList<>();
        products.add(testProduct);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", testClient, products);
        Assertions.assertTrue(decoratorRepository.create(order));

        OrderMGD updated = new OrderMGD(1L, date, "Kraków", testClient, products);

        Assertions.assertTrue(decoratorRepository.update(updated));

        OrderMGD mgd = mongoOrderRepository.read(order.getId());
        OrderJson redis = redisOrderRepository.read(order.getId());
        Assertions.assertEquals(mgd.getProducts().size(), redis.getProducts().size());
        Assertions.assertEquals(mgd.getId(), redis.getId());
        Assertions.assertEquals(mgd.getDate(), redis.getDate());
        Assertions.assertEquals(mgd.getClient().getName(), redis.getClient().getName());
        Assertions.assertEquals(mgd.getClient().getSurname(), redis.getClient().getSurname());
        Assertions.assertEquals(mgd.getAddress(), redis.getAddress());

        Assertions.assertEquals("Kraków", mgd.getAddress());
        Assertions.assertEquals("Kraków", redis.getAddress());
    }

    @Test
    public void deleteOrderTest(){
        Date date = new Date();
        List<ProductMGD> products = new ArrayList<>();
        products.add(testProduct);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", testClient, products);
        Assertions.assertTrue(decoratorRepository.create(order));

        Assertions.assertFalse(mongoOrderRepository.findAll().isEmpty());
        Assertions.assertFalse(redisOrderRepository.findAll().isEmpty());

        Assertions.assertTrue(decoratorRepository.delete(order.getId()));

        Assertions.assertTrue(mongoOrderRepository.findAll().isEmpty());
        Assertions.assertTrue(redisOrderRepository.findAll().isEmpty());
    }
}
