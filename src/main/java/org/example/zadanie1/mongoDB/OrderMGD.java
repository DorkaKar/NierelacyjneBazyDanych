package org.example.zadanie1.mongoDB;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;


import java.util.Date;
import java.util.List;

public class OrderMGD {
    @BsonProperty("id")
    private long id;
    @BsonProperty("date")
    private Date date;
    @BsonProperty("address")
    private String address;
    @BsonProperty("client")
    private ClientMGD client;
    @BsonProperty("products")
    private List<ProductMGD> products;

    @BsonCreator
    public OrderMGD(@BsonProperty("id") long id,
                    @BsonProperty("date") Date date,
                    @BsonProperty("address") String address,
                    @BsonProperty("client") ClientMGD client,
                    @BsonProperty("products") List<ProductMGD> products) {
        this.id = id;
        this.date = date;
        this.address = address;
        this.client = client;
        this.products = products;
    }

    public OrderMGD() {

    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public ClientMGD getClient() {
        return client;
    }

    public void setClient(ClientMGD client) {
        this.client = client;
    }

    public List<ProductMGD> getProducts() {
        return products;
    }

    public void setProducts(List<ProductMGD> products) {
        this.products = products;
    }
}
