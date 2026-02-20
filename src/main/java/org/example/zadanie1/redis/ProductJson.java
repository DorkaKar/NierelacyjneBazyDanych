package org.example.zadanie1.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class ProductJson {
    @JsonbProperty("id")
    private long id;
    @JsonbProperty("price")
    private float price;
    @JsonbProperty("available")
    private int available;
    @JsonbProperty("quantity")
    private int quantity;
    @JsonbProperty("brand")
    private String brand;
    @JsonbProperty("type")
    private String type;
    @JsonbProperty("length")
    private float length;
    @JsonbProperty("weight")
    private float weight;
    @JsonbProperty("size")
    private int size;

    @JsonbCreator
    public ProductJson(@JsonbProperty("id") long id,
                       @JsonbProperty("price") float price,
                       @JsonbProperty("available") int available,
                       @JsonbProperty("quantity") int quantity,
                       @JsonbProperty("brand") String brand,
                       @JsonbProperty("type") String type,
                       @JsonbProperty("length") float length,
                       @JsonbProperty("weight") float weight,
                       @JsonbProperty("size") int size) {
        this.id = id;
        this.price = price;
        this.available = available;
        this.quantity = quantity;
        this.brand = brand;
        this.type = type;
        this.length = length;
        this.weight = weight;
        this.size = size;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
