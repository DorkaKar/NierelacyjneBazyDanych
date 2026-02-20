package org.example.zadanie1.manager;

import org.example.zadanie1.data.*;
import org.example.zadanie1.managers.OrderManager;
import org.example.zadanie1.managers.ProductManager;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class OrderManagerTest {
    private OrderManager orderManager;
    private ProductManager productManager;

    private Order createTestOrder(long id, Date date, String address, long clientId) {
        Client client = new Client(clientId, "Imie","Nazwisko");
        Boots boots = new Boots();
        boots.setId(10L);
        boots.setPrice(100.0F);
        boots.setAvailable(1);
        boots.setQuantity(100);
        boots.setBrand("BrandA");
        boots.setSize(42);

        Ski ski = new Ski();
        ski.setId(20L);
        ski.setPrice(200.0F);
        ski.setAvailable(1);
        ski.setQuantity(100);
        ski.setBrand("BrandB");
        ski.setLength(160.0F);

        List<Product> products = new ArrayList<>();
        products.add(boots);
        products.add(ski);

        productManager.addProduct(boots);
        productManager.addProduct(ski);

        Order order = new Order();
        order.setId(id);
        order.setDate(date);
        order.setAddress(address);
        order.setClient(client);
        order.setProducts(products);

        return order;
    }

    @BeforeEach
    public void setUp() throws InterruptedException {
        new OrderMgdRepository().getMongoDatabase().getCollection("orders").drop();
        orderManager = new OrderManager();
        productManager = new ProductManager();
    }

    @AfterEach
    public void tearDown() throws Exception {
        if (orderManager != null) {
            orderManager.close();

        }
    }

    @Test
    public void addOrderTest() {
        Date date = new Date(System.currentTimeMillis());
        Order order = createTestOrder(1L, date, "ul. Testowa 1", 1L);
        assertTrue(orderManager.addOrder(order));
        Order found = orderManager.findOrderById((1L));
        assertNotNull(found);
        assertEquals(1L, found.getId());
        assertEquals(date, found.getDate());
        assertEquals("ul. Testowa 1", found.getAddress());
        assertNotNull(found.getProducts());
        assertEquals(2, found.getProducts().size());
    }

    @Test
    public void updateOrderTest() {
        Date date = new Date(System.currentTimeMillis());
        Order order = createTestOrder(2L, date, "ul. Testowa 1", 1L);
        assertTrue(orderManager.addOrder(order));
        order.setAddress("ul. Testowa 2");
        assertTrue(orderManager.updateOrder(order));
        assertEquals("ul. Testowa 2", orderManager.findOrderById((2L)).getAddress());
    }

    @Test
    public void deleteOrderTest() {
        Date date = new Date(System.currentTimeMillis());
        Order order = createTestOrder(3L, date, "ul. Testowa 1", 1L);
        assertTrue(orderManager.addOrder(order));
        int out = orderManager.findAllOrders().size();
        assertTrue(orderManager.removeOrder(order));
        assertEquals(out -1, orderManager.findAllOrders().size());

    }
    @Test
    public void deleteByIdOrderTest() {
        Date date = new Date(System.currentTimeMillis());
        Order order = createTestOrder(4L, date, "ul. Testowa 1", 1L);
        assertTrue(orderManager.addOrder(order));
        int out = orderManager.findAllOrders().size();
        assertTrue(orderManager.removeOrder(4L));
        assertEquals(out - 1, orderManager.findAllOrders().size());

    }

    @Test
    public void findOrderTest() {
        Date date = new Date(System.currentTimeMillis());
        Order order = createTestOrder(5L, date, "ul. Testowa 1", 1L);
        assertTrue(orderManager.addOrder(order));
        assertEquals(5, orderManager.findOrderById(5L).getId());
        assertEquals(5, orderManager.findOrder(order).getId());
    }

}
