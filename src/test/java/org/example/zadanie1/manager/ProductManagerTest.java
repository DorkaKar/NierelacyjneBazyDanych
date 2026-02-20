package org.example.zadanie1.manager;

import org.example.zadanie1.data.Boots;
import org.example.zadanie1.managers.ProductManager;
import org.example.zadanie1.data.Product;
import org.example.zadanie1.repository.mongoRepository.ProductMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductManagerTest {
    private ProductManager productManager;

    @BeforeEach
    public void setUp() {
        new ProductMgdRepository().getMongoDatabase().getCollection("products").drop();
        productManager = new ProductManager();
    }

    @AfterEach
    public void tearDown() throws Exception {
        if (productManager != null) {
            productManager.close();
        }
    }

    @Test
    public void addProductTest() {
        Product product = new Boots(1L, 349.99F, 3, 1, "Salomon");
        Assertions.assertTrue(productManager.addProduct(product));
        Assertions.assertEquals(1, productManager.findAllProducts().size());
    }

    @Test
    public void deleteProductTest() {
        Product product = new Boots(1L, 349.99F, 3, 1, "Salomon");
        Assertions.assertTrue(productManager.addProduct(product));
        Assertions.assertEquals(1, productManager.findAllProducts().size());
        Assertions.assertTrue(productManager.removeProduct(product));
        Assertions.assertEquals(0, productManager.findAllProducts().size());
    }

    @Test
    public void deleteByIDTest() {
        Product product = new Boots(1L, 349.99F, 3, 1, "Salomon");
        Assertions.assertTrue(productManager.addProduct(product));
        Assertions.assertEquals(1, productManager.findAllProducts().size());
        Assertions.assertTrue(productManager.removeProduct(1L));
        Assertions.assertEquals(0, productManager.findAllProducts().size());
    }

    @Test
    public void findProductTest() {
        Product product = new Boots(1L, 349.99F, 3, 1, "Salomon");
        Assertions.assertTrue(productManager.addProduct(product));

        Assertions.assertEquals(1, productManager.findAllProducts().size());
        Assertions.assertEquals(1L, productManager.findProduct(1L).getId());
    }

    @Test
    public void updateProductTest() {
        Product product = new Boots(1L, 349.99F, 3, 1, "Salomon");
        Assertions.assertTrue(productManager.addProduct(product));
        product.setQuantity(6);
        Assertions.assertTrue(productManager.updateProduct(product));
        Assertions.assertEquals(6, productManager.findProduct(1L).getQuantity());
    }
}
