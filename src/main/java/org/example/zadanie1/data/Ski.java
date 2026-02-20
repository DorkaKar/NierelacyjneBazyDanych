package org.example.zadanie1.data;

public class Ski extends Product {
    private float length;

    public Ski(long id, float price, int quantity, int available, String brand) {
        super(id, price, quantity, available, brand);
    }

    public Ski() {
    }

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }
}
