package org.example.zadanie1.repository.mongo;
import org.example.zadanie1.managers.ClientManager;
import org.example.zadanie1.managers.ProductManager;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class OrderRepositoryTest {
    OrderMgdRepository orderRepository = new OrderMgdRepository();
    ProductManager productManager = new ProductManager();
    ClientManager clientManager = new ClientManager();

    @BeforeEach
    public void before() {
        orderRepository.getMongoDatabase().getCollection("orders").drop();
    }
    @AfterEach
    public void after() throws Exception {
        orderRepository.close();
    }
    @Test
    public void addOrder() {
        Date date = new Date();
        ClientMGD client = new ClientMGD(1L, "Adam", "Kowalski");
        clientManager.addClientMGD(client);
        ProductMGD product1 = new ProductMGD(1L,20.99F,2,1,"test","Boots",42,null,null);
        ProductMGD product2 = new ProductMGD(2L,20.99F,2,1,"test","Boots",42,null,null);
        List<ProductMGD> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        productManager.addProductMGD(product1);
        productManager.addProductMGD(product2);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", client, products);
        Assertions.assertTrue(orderRepository.create(order));
    }

    @Test
    public void deleteOrder() {
        Date date = new Date();
        ClientMGD client = new ClientMGD(1L, "Adam", "Kowalski");
        clientManager.addClientMGD(client);
        ProductMGD product1 = new ProductMGD(1L,20.99F,2,1,"test","Boots",42,null,null);
        ProductMGD product2 = new ProductMGD(2L,20.99F,2,1,"test","Boots",42,null,null);
        List<ProductMGD> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        productManager.addProductMGD(product1);
        productManager.addProductMGD(product2);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", client, products);
        Assertions.assertTrue(orderRepository.create(order));
        Assertions.assertTrue(orderRepository.delete(order.getId()));
        Assertions.assertEquals(0, orderRepository.findAll().size());
    }

    @Test
    void createOrderNoClient() {
        Date date = new Date();
        ProductMGD product1 = new ProductMGD(1L,20.99F,2,1,"test","Boots",42,null,null);
        ProductMGD product2 = new ProductMGD(2L,20.99F,2,1,"test","Boots",42,null,null);
        List<ProductMGD> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        productManager.addProductMGD(product1);
        productManager.addProductMGD(product2);

        OrderMGD order = new OrderMGD(1L, date, "Warszawa", null, products);
        Assertions.assertFalse(orderRepository.create(order));
    }
    @Test
    void createOrderProductAvailable() {
        Date date = new Date();
        ClientMGD client = new ClientMGD(5L, "Adam", "Kowalski");
        clientManager.addClientMGD(client);
        ProductMGD product1 = new ProductMGD(7L,20.99F,2,1,"test","Boots",42,null,null);
        List<ProductMGD> products = new ArrayList<>();
        products.add(product1);
        productManager.addProductMGD(product1);
        OrderMGD order = new OrderMGD(1L, date, "Warszawa", client, products);
        Assertions.assertTrue(orderRepository.create(order));
        OrderMGD order2 =new OrderMGD(2L, date, "Kraków", client, products);
        Assertions.assertTrue(orderRepository.create(order2));
        OrderMGD order3 =new OrderMGD(3L, date, "Gdańsk", client, products);
        Assertions.assertFalse(orderRepository.create(order3));
    }


}
