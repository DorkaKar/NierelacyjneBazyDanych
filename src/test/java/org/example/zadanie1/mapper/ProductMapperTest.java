package org.example.zadanie1.mapper;

import org.example.zadanie1.data.Boots;
import org.example.zadanie1.data.Product;
import org.example.zadanie1.data.Ski;
import org.example.zadanie1.data.SkiHelmet;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.redis.ProductJson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ProductMapperTest {
    @Test
    void productToMongoBoots(){
        Boots boots = new Boots();
        boots.setId(1L);
        boots.setPrice(299.99F);
        boots.setAvailable(1);
        boots.setQuantity(10);
        boots.setBrand("Salomon");
        boots.setSize(42);

        ProductMGD productMGD = ProductMapper.productToMongo(boots);

        assertNotNull(productMGD);
        assertEquals(1L, productMGD.getId());
        assertEquals(299.99F, productMGD.getPrice());
        assertEquals(1, productMGD.getAvailable());
        assertEquals(10, productMGD.getQuantity());
        assertEquals("Salomon", productMGD.getBrand());
        assertEquals("Boots", productMGD.getProductType());
        assertEquals(42, productMGD.getSize());
        assertEquals(0, productMGD.getLength());
        assertEquals(0, productMGD.getWeight());
    }

    @Test
    void mongoToProductBootsTest(){
        ProductMGD productMGD = new ProductMGD();
        productMGD.setId(1L);
        productMGD.setPrice(299.99F);
        productMGD.setAvailable(1);
        productMGD.setQuantity(10);
        productMGD.setBrand("Salomon");
        productMGD.setProductType("Boots");
        productMGD.setSize(42);

        Product product = ProductMapper.mongoToProduct(productMGD);

        assertNotNull(product);
        assertInstanceOf(Boots.class, product);
        Boots boots = (Boots) product;
        assertEquals(1L, boots.getId());
        assertEquals(299.99F, boots.getPrice());
        assertEquals(1, boots.isAvailable());
        assertEquals(10, boots.getQuantity());
        assertEquals("Salomon", boots.getBrand());
        assertEquals(42, boots.getSize());
    }

    @Test
    void productToMongoSki(){
        Ski ski = new Ski();
        ski.setId(2L);
        ski.setPrice(899.99F);
        ski.setAvailable(1);
        ski.setQuantity(5);
        ski.setBrand("Atomic");
        ski.setLength(170.0F);

        ProductMGD productMGD = ProductMapper.productToMongo(ski);

        assertNotNull(productMGD);
        assertEquals(2L, productMGD.getId());
        assertEquals(899.99F, productMGD.getPrice());
        assertEquals(1, productMGD.getAvailable());
        assertEquals(5, productMGD.getQuantity());
        assertEquals("Atomic", productMGD.getBrand());
        assertEquals("Ski", productMGD.getProductType());
        assertEquals(170.0F, productMGD.getLength());
        assertEquals(0, productMGD.getSize());
        assertEquals(0, productMGD.getWeight());
    }
    @Test
    void mongoToProductSkiTest() {
        ProductMGD productMGD = new ProductMGD();
        productMGD.setId(2L);
        productMGD.setPrice(899.99F);
        productMGD.setAvailable(1);
        productMGD.setQuantity(5);
        productMGD.setBrand("Atomic");
        productMGD.setProductType("Ski");
        productMGD.setLength(170.0F);

        Product product = ProductMapper.mongoToProduct(productMGD);

        assertNotNull(product);
        assertInstanceOf(Ski.class, product);
        Ski ski = (Ski) product;
        assertEquals(2L, ski.getId());
        assertEquals(899.99F, ski.getPrice());
        assertEquals(1, ski.isAvailable());
        assertEquals(5, ski.getQuantity());
        assertEquals("Atomic", ski.getBrand());
        assertEquals(170.0F, ski.getLength());
    }

    @Test
    void productToMongoSkiHelmetTest(){
        SkiHelmet skiHelmet = new SkiHelmet();
        skiHelmet.setId(3L);
        skiHelmet.setPrice(199.99F);
        skiHelmet.setAvailable(0);
        skiHelmet.setQuantity(0);
        skiHelmet.setBrand("Smith");
        skiHelmet.setWeight(0.45F);

        ProductMGD productMGD = ProductMapper.productToMongo(skiHelmet);

        assertNotNull(productMGD);
        assertEquals(3L, productMGD.getId());
        assertEquals(199.99F, productMGD.getPrice());
        assertEquals(0, productMGD.getAvailable());
        assertEquals(0, productMGD.getQuantity());
        assertEquals("Smith", productMGD.getBrand());
        assertEquals("SkiHelmet", productMGD.getProductType());
        assertEquals(0.45F, productMGD.getWeight());
        assertEquals(0, productMGD.getSize());
        assertEquals(0, productMGD.getLength());

    }

    @Test
    void mongoToProductSkiHelmetTest(){
        ProductMGD productMGD = new ProductMGD();
        productMGD.setId(3L);
        productMGD.setPrice(199.99F);
        productMGD.setAvailable(0);
        productMGD.setQuantity(0);
        productMGD.setBrand("Smith");
        productMGD.setProductType("SkiHelmet");
        productMGD.setWeight(0.45F);

        Product product = ProductMapper.mongoToProduct(productMGD);

        assertNotNull(product);
        assertInstanceOf(SkiHelmet.class, product);
        SkiHelmet skiHelmet = (SkiHelmet) product;
        assertEquals(3L, skiHelmet.getId());
        assertEquals(199.99F, skiHelmet.getPrice());
        assertEquals(0, skiHelmet.isAvailable());
        assertEquals(0, skiHelmet.getQuantity());
        assertEquals("Smith", skiHelmet.getBrand());
        assertEquals(0.45F, skiHelmet.getWeight());

    }

    @Test
    public void mongoToRedisProductTest(){
        ProductMGD productMGD = new ProductMGD();
        productMGD.setId(3L);
        productMGD.setPrice(199.99F);
        productMGD.setAvailable(0);
        productMGD.setQuantity(0);
        productMGD.setBrand("Smith");
        productMGD.setProductType("SkiHelmet");
        productMGD.setWeight(0.45F);
        productMGD.setSize(0);
        productMGD.setLength(0F);

        ProductJson product = ProductMapper.mongoToRedis(productMGD);

        assertNotNull(product);
        assertInstanceOf(ProductJson.class, product);

        assertEquals(3L, product.getId());
        assertEquals(199.99F, product.getPrice());
        assertEquals(0, product.getAvailable());
        assertEquals(0, product.getQuantity());
        assertEquals("Smith", product.getBrand());
        assertEquals(0.45F, product.getWeight());
        assertEquals(0, product.getSize());
        assertEquals(0F, product.getLength());
    }

    @Test
    public void redisToMongoTest() {
        ProductJson productJson = new ProductJson(3L,
                199.99F,
                0,
                0,
                "Nike",
                "Boots",
                0,
                0,
                42);
        ProductMGD product = ProductMapper.redisToMongo(productJson);
        assertNotNull(product);
        assertInstanceOf(ProductMGD.class, product);
        assertEquals(3L, product.getId());
        assertEquals(199.99F, product.getPrice());
        assertEquals(0, product.getAvailable());
        assertEquals(0, product.getQuantity());
        assertEquals("Nike", product.getBrand());
        assertEquals("Boots", product.getProductType());
        assertEquals(0, product.getWeight());
        assertEquals(42, product.getSize());
        assertEquals(0, product.getLength());
    }

}
