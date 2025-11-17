package com.training.practice;

public interface VendingMachineInterface {
    abstract void displayProducts();
    abstract void insertCoin(int amount);
    abstract void selectProduct(int productIndex);
    
}
