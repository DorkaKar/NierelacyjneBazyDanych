package org.example.zadanie1.mongoDB;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class ProductMGD {
    @BsonProperty("id")
    private long id;
    @BsonProperty("price")
    private float price;
    @BsonProperty("available")
    private int available;
    @BsonProperty("quantity")
    private int quantity;
    @BsonProperty("brand")
    private String brand;
    @BsonProperty("productType")
    private String productType;
    @BsonProperty("size")
    private Integer size;
    @BsonProperty("length")
    private Float length;
    @BsonProperty("weight")
    private Float weight;


    @BsonCreator
    public ProductMGD(
            @BsonProperty("id") long id,
            @BsonProperty("price") float price,
            @BsonProperty("quantity") int quantity,
            @BsonProperty("available") int available,
            @BsonProperty("brand") String brand,
            @BsonProperty("productType") String productType,
            @BsonProperty("size") Integer size,
            @BsonProperty("length") Float length,
            @BsonProperty("weight") Float weight) {
        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
        this.brand = brand;
        this.productType = productType;
        this.size = size;
        this.length = length;
        this.weight = weight;
    }

    public ProductMGD() {

    }

    public void setProductType(String type) {
        this.productType = type;
    }

    public String getProductType() {
        return productType;
    }

    public Integer getSize() {
        return size;
    }

    public Float getLength() {
        return length;
    }

    public Float getWeight() {
        return weight;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public void setLength(Float length) {
        this.length = length;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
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


//    public void setAvailable(boolean available) {
//        if (available) {
//            this.available = 1;
//        }
//        else {
//            this.available = 0;
//        }
//    }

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
}
