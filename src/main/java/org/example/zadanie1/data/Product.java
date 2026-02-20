package org.example.zadanie1.data;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.DEDUCTION,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Boots.class, name = "boots"),
        @JsonSubTypes.Type(value = Ski.class, name = "ski"),
        @JsonSubTypes.Type(value = SkiHelmet.class, name = "skiHelmet")
})
public abstract class Product {
    private long id;
    private float price;
    private int available;
    private int quantity;
    private String brand;

    public Product(long id, float price, int quantity, int available, String brand) {
        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
        this.brand = brand;
    }

    public Product() {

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

    public int isAvailable() {
        return available;
    }

//    public void setAvailable(boolean available) {
//        if (available) {
//            this.available = 1;
//        }
//        else {
//            this.available = 0;
//        }
//    }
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
