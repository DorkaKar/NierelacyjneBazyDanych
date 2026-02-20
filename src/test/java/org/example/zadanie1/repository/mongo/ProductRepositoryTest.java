package org.example.zadanie1.repository.mongo;

import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.repository.mongoRepository.ProductMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductRepositoryTest {
    ProductMgdRepository productRepository = new ProductMgdRepository();

    @BeforeEach
    public void before() {
        productRepository.getMongoDatabase().getCollection("products").drop();
    }
    @AfterEach
    public void after() throws Exception {
        productRepository.close();
    }

    @Test
    public void addProduct() {
        ProductMGD product = new ProductMGD(1L, 349.99F, 3, 1, "Salomon", "Boots", 41, 0F, 0F);
        Assertions.assertTrue(productRepository.create(product));
        Assertions.assertEquals(1, productRepository.findAll().size());
    }
    @Test
    public void deleteProduct() {
        ProductMGD product = new ProductMGD(1L, 349.99F, 3, 1, "Salomon", "Boots", 41, 0F, 0F);
        Assertions.assertTrue(productRepository.create(product));
        Assertions.assertTrue(productRepository.delete(1L));
        Assertions.assertEquals(0, productRepository.findAll().size());
    }
    @Test
    public void updateProduct() {
        ProductMGD product = new ProductMGD(1L, 349.99F, 3, 1, "Salomon", "Boots", 41, 0F, 0F);
        Assertions.assertTrue(productRepository.create(product));
        product.setQuantity(5);
        Assertions.assertTrue(productRepository.update(product));
        Assertions.assertEquals(5, productRepository.read(1L).getQuantity());
    }
}
