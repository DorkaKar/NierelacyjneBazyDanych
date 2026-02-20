package org.example.zadanie1.managers;

import org.example.zadanie1.data.Product;
import org.example.zadanie1.mapper.ProductMapper;
import org.example.zadanie1.mongoDB.ProductMGD;
import org.example.zadanie1.repository.mongoRepository.ProductMgdRepository;

import java.util.ArrayList;
import java.util.List;

public class ProductManager implements AutoCloseable {
    private final ProductMgdRepository productRepository;

    public ProductManager() {
        this.productRepository = new ProductMgdRepository();
    }

    public boolean addProduct(Product product) {
        return productRepository.create(ProductMapper.productToMongo(product));
    }

    public boolean addProductMGD(ProductMGD productMGD) {
        return productRepository.create(productMGD);
    }

    public boolean updateProduct(Product product) {
        return productRepository.update(ProductMapper.productToMongo(product));
    }

    public boolean removeProduct(Product product) {
        return productRepository.delete(product.getId());
    }
    public boolean removeProduct(long id) {
        return productRepository.delete(id);
    }

    public Product findProduct(long id) {
        return ProductMapper.mongoToProduct(productRepository.read(id));
    }
    public List<Product> findAllProducts() {
        List<Product> products = new ArrayList<>();
        for(ProductMGD productMGD : productRepository.findAll()){
            products.add(ProductMapper.mongoToProduct(productMGD));
        }
        return products;
    }

    @Override
    public void close() throws Exception {
        productRepository.close();
    }
}
