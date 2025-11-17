package com.training.practice;

public class Product {
    private String name;
    private int quantity;
    private int price;

    public Product(String name, int quantity, int price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getPrice() { return price; }

    public void reduceQuantity() {
        if (quantity > 0) quantity--;
    }
}

