package org.example.zadanie1.data;

public class Boots extends Product {
    private int size;

    public Boots(long id, float price, int quantity, int available, String brand) {
        super(id, price, quantity, available, brand);
    }

    public Boots() {
        super();
    }

//    public Boots(){
//
//    }

//    public Boots(long id, long quantity) {
//
//    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

//    public Boots(int size) {
//        this.size = size;
//    }
}
