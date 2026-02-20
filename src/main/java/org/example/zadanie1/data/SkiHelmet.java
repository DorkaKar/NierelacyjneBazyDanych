package org.example.zadanie1.data;

public class SkiHelmet extends Product {
    private float weight;

    public SkiHelmet(long id, float price, int quantity, int available, String brand) {
        super(id, price, quantity, available, brand);
    }

    public SkiHelmet() {

    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }
}
