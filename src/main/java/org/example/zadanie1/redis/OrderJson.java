package org.example.zadanie1.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;


import java.util.Date;
import java.util.List;

public class OrderJson {
    @JsonbProperty("id")
    private long id;
    @JsonbProperty("date")
    private Date date;
    @JsonbProperty("address")
    private String address;
    @JsonbProperty("client")
    private ClientJson client;
    @JsonbProperty("products")
    private List<ProductJson> products;

    @JsonbCreator
    public OrderJson(@JsonbProperty("id") long id,
                     @JsonbProperty("date") Date date,
                     @JsonbProperty("address") String address,
                     @JsonbProperty("client") ClientJson client,
                     @JsonbProperty("products") List<ProductJson> products) {
        this.id = id;
        this.date = date;
        this.address = address;
        this.client = client;
        this.products = products;
    }

    public OrderJson() {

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

    public ClientJson getClient() {
        return client;
    }

    public void setClient(ClientJson client) {
        this.client = client;
    }

    public List<ProductJson> getProducts() {
        return products;
    }

    public void setProducts(List<ProductJson> products) {
        this.products = products;
    }
}

