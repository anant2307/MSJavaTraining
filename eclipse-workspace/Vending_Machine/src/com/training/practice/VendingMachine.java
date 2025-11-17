package com.training.practice;

import java.util.*;

public class VendingMachine implements VendingMachineInterface {
    private List<Product> products;
    private int insertedAmount;
    private int machineBalance;

    public VendingMachine() {
        products = new ArrayList<>();
        insertedAmount = 0;
        machineBalance = 100;
        loadProducts();
    }

    private void loadProducts() {
        products.add(new Product("Coke", 5, 10));
        products.add(new Product("Pepsi", 3, 12));
        products.add(new Product("Water", 10, 8));
        products.add(new Product("Juice", 2, 15));
    }

    @Override
    public void displayProducts() {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " - Rs " + p.getPrice() + " (" + p.getQuantity() + " left)");
        }
    }

    @Override
    public void insertCoin(int amount) {
        insertedAmount += amount;
        System.out.println("Inserted Rs " + amount + ". Total inserted: Rs " + insertedAmount);
    }

    @Override
    public void selectProduct(int productIndex) {
        if (productIndex < 1 || productIndex > products.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        Product selected = products.get(productIndex - 1);

        if (selected.getQuantity() == 0) {
            System.out.println("Product out of stock.");
            return;
        }

        int price = selected.getPrice();

        if (insertedAmount == price) {
            dispenseProduct(selected);
        } else if (insertedAmount > price) {
            int change = insertedAmount - price;
            if (machineBalance >= change) {
                dispenseProduct(selected);
                machineBalance -= change;
                System.out.println("Returning change: Rs " + change);
            } else {
                System.out.println("Not enough change in machine. Returning full amount.");
            }
        } else {
            System.out.println("Insufficient amount. Returning Rs " + insertedAmount);
        }

        insertedAmount = 0; 
    }

    private void dispenseProduct(Product p) {
        p.reduceQuantity();
        System.out.println("Dispensing: " + p.getName());
    }

	
}
