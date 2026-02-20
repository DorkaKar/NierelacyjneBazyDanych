package org.example.zadanie1.mapper;

import org.example.zadanie1.data.*;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.redis.ClientJson;
import org.example.zadanie1.redis.OrderJson;
import org.example.zadanie1.redis.ProductJson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class OrderMapperTest {
    @Test
    void orderToMongoTest() {
        Date now = new Date(System.currentTimeMillis());
        Client client = new Client(2, "Ala", "Kowalska");

        Boots boots = new Boots();
        boots.setId(1L);
        boots.setPrice(299.99F);
        boots.setAvailable(1);
        boots.setQuantity(10);
        boots.setBrand("Salomon");
        boots.setSize(42);

        Ski ski = new Ski();
        ski.setId(2L);
        ski.setPrice(899.99F);
        ski.setAvailable(0);
        ski.setQuantity(5);
        ski.setBrand("Atomic");
        ski.setLength(170.0F);

        List<Product> products = Arrays.asList(boots, ski);

        Order order = new Order();
        order.setId(3L);
        order.setDate(now);
        order.setAddress("ul. Testowa 123");
        order.setClient(client);
        order.setProducts(products);

        OrderMGD orderMGD = OrderMapper.orderToMongo(order);

        assertNotNull(orderMGD);
        assertEquals(3L, orderMGD.getId());
        assertEquals(now, orderMGD.getDate());
        assertEquals("ul. Testowa 123", orderMGD.getAddress());

        assertNotNull(orderMGD.getProducts());
        assertEquals(products.size(), orderMGD.getProducts().size());
        List<Long> expectedProductIds = products.stream().map(Product::getId).toList();
        List<Long> actualProductIds = orderMGD.getProducts().stream().map(ProductMGD::getId).toList();
        assertEquals(expectedProductIds, actualProductIds);

        if (orderMGD.getClient() != null) {
            assertEquals(client.getId(), orderMGD.getClient().getId());
            assertEquals(client.getName(), orderMGD.getClient().getName());
            assertEquals(client.getSurname(), orderMGD.getClient().getSurname());

        }
    }

    @Test
    void mongoToOrderTest() {
        Date now = new Date(System.currentTimeMillis());
        ClientMGD clientMGD = new ClientMGD(4L,"Jan","Kowalski");

        ProductMGD product1 = new ProductMGD();
        product1.setId(3L);
        product1.setPrice(199.99F);
        product1.setAvailable(0);
        product1.setQuantity(0);
        product1.setBrand("Smith");
        product1.setProductType("SkiHelmet");
        product1.setWeight(0.45F);

        ProductMGD product2 = new ProductMGD();
        product2.setId(2L);
        product2.setPrice(899.99F);
        product2.setAvailable(1);
        product2.setQuantity(5);
        product2.setBrand("Atomic");
        product2.setProductType("Ski");
        product2.setLength(170.0F);

        List<ProductMGD> products = Arrays.asList(product1, product2);

        OrderMGD orderMGD = new OrderMGD();
        orderMGD.setId(7L);
        orderMGD.setDate(now);
        orderMGD.setAddress("ul. Przykladowa 9");
        orderMGD.setClient(clientMGD);
        orderMGD.setProducts(products);

        Order order = OrderMapper.mongoToOrder(orderMGD);

        assertNotNull(order);
        assertEquals(7L, order.getId());
        assertEquals(now, order.getDate());
        assertEquals("ul. Przykladowa 9", order.getAddress());

        assertNotNull(order.getClient());
        assertEquals(clientMGD.getId(), order.getClient().getId());
        assertEquals(clientMGD.getName(), order.getClient().getName());
        assertEquals(clientMGD.getSurname(), order.getClient().getSurname());

        assertNotNull(order.getProducts());
        assertEquals(products.size(), order.getProducts().size());

        List<Long> expectedIds = products.stream().map(ProductMGD::getId).collect(Collectors.toList());
        List<Long> actualIds = order.getProducts().stream().map(Product::getId).collect(Collectors.toList());
        assertEquals(expectedIds, actualIds);
    }
    @Test
    public void mongoToRedisTest(){
        Date now = new Date(System.currentTimeMillis());
        ClientMGD clientMGD = new ClientMGD(4L,"Jan","Kowalski");

        ProductMGD product1 = new ProductMGD();
        product1.setId(3L);
        product1.setPrice(199.99F);
        product1.setAvailable(0);
        product1.setQuantity(0);
        product1.setBrand("Smith");
        product1.setProductType("SkiHelmet");
        product1.setWeight(0.45F);
        product1.setLength(0F);
        product1.setSize(0);

        ProductMGD product2 = new ProductMGD();
        product2.setId(2L);
        product2.setPrice(899.99F);
        product2.setAvailable(1);
        product2.setQuantity(5);
        product2.setBrand("Atomic");
        product2.setProductType("Ski");
        product2.setLength(170.0F);
        product2.setSize(0);
        product2.setWeight(0F);

        List<ProductMGD> products = Arrays.asList(product1, product2);

        OrderMGD orderMGD = new OrderMGD();
        orderMGD.setId(7L);
        orderMGD.setDate(now);
        orderMGD.setAddress("ul. Przykladowa 9");
        orderMGD.setClient(clientMGD);
        orderMGD.setProducts(products);

        OrderJson order = OrderMapper.mongoToRedis(orderMGD);

        assertNotNull(order);
        assertEquals(7L, order.getId());
        assertEquals(now, order.getDate());
        assertEquals("ul. Przykladowa 9", order.getAddress());

        assertNotNull(order.getClient());
        assertEquals(clientMGD.getId(), order.getClient().getId());
        assertEquals(clientMGD.getName(), order.getClient().getName());
        assertEquals(clientMGD.getSurname(), order.getClient().getSurname());

        assertNotNull(order.getProducts());
        assertEquals(products.size(), order.getProducts().size());

        List<Long> expectedIds = products.stream().map(ProductMGD::getId).collect(Collectors.toList());
        List<Long> actualIds = order.getProducts().stream().map(ProductJson::getId).collect(Collectors.toList());
        assertEquals(expectedIds, actualIds);
    }

    @Test
    public void redisToMongoTest(){
        Date now = new Date(System.currentTimeMillis());
        ClientJson clientJson = new ClientJson(4L,"Jan","Kowalski");
        ProductJson productJson = new ProductJson(3L,
                199.99F,
                0,
                0,
                "Nike",
                "Boots",
                0,
                0,
                42);
        ProductJson productJson2 = new ProductJson(4L,
                199.99F,
                1,
                8,
                "4F",
                "Ski",
                2.5F,
                0,
                0);
        List<ProductJson> products = Arrays.asList(productJson, productJson2);
        OrderJson orderJson = new OrderJson();
        orderJson.setId(7L);
        orderJson.setDate(now);
        orderJson.setAddress("ul. Przykladowa 9");
        orderJson.setClient(clientJson);
        orderJson.setProducts(products);

        OrderMGD order = OrderMapper.redisToMongo(orderJson);
        assertNotNull(order);
        assertInstanceOf(OrderMGD.class, order);
        assertEquals(7L, order.getId());
        assertEquals(now, order.getDate());
        assertEquals("ul. Przykladowa 9", order.getAddress());
        assertNotNull(order.getClient());
        assertEquals(clientJson.getId(), order.getClient().getId());

        assertNotNull(order.getProducts());
        assertEquals(products.size(), order.getProducts().size());

        List<Long> expectedIds = products.stream().map(ProductJson::getId).collect(Collectors.toList());
        List<Long> actualIds = order.getProducts().stream().map(ProductMGD::getId).collect(Collectors.toList());
        assertEquals(expectedIds, actualIds);
    }
}
