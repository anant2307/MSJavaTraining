package com.training.practice;

import java.util.Scanner;


public class FinalRunning {
    public static void main(String[] args) {
        VendingMachineInterface vm = new VendingMachine();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            vm.displayProducts();
            System.out.println("Enter product number or type 'exit':");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting Vending Machine. Thank you!");
                break;
            }

            try {
                int productIndex = Integer.parseInt(input);

                System.out.println("Insert coins (Accepted: 1, 2, 5, 10). Type 'done' when finished:");
                while (true) {
                    String coinInput = scanner.nextLine();
                    if (coinInput.equalsIgnoreCase("done")) {
                        break;
                    }

                    try {
                        int coin = Integer.parseInt(coinInput);
                        if (coin == 1 || coin == 2 || coin == 5 || coin == 10) {
                            vm.insertCoin(coin);
                        } else {
                            System.out.println("Invalid coin. Accepted coins: 1, 2, 5, 10");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a coin value or 'done'.");
                    }
                }

                vm.selectProduct(productIndex);
            } catch (NumberFormatException e) {
                System.out.println("Invalid product selection.");
            }
        }

        scanner.close();
    }
}
