package com.tcs.training;

public class ATM extends Thread{
//	private int atmID;
//	private String location;
//	private boolean status;
//	
//	private int currency500;
//	private int currency200;
//	private int currency100;
//	
//	private Bank bank;
	
	double balance;
	Account a;
	Bank b;
	public ATM(Bank b, Account a, double balance) {
		this.b = b;
		this.a = a;
		this.balance = balance;
	}
	@Override
	public void run() {

		b.deposit(a.getAccountNumber(), balance);

	}
	// only amount, only denomination
	
//	public ATM(Bank bank, int atmID, String location, boolean status, int currency500, int currency200, int currency100) {
//		this.bank = bank;
//		this.atmID = atmID;
//		this.location = location;
//		this.status = status;
//		this.currency500 = currency500;
//		this.currency200 = currency200;
//		this.currency100 = currency100;
//	}
//	
//	
//	public void dispence(int accountNumber, int amount, int cashIn500, int cashIn200, int cashIn100) {
//		Account accounts[] = bank.getAccounts();
//		
//		for (Account account: accounts) {
//			
//			if (account.getAccountNumber() == accountNumber) {
//				if (account.getBalance() >= amount) {
//					if (amount == ((500*cashIn500) + (200*cashIn200) + (100*cashIn100))) {
//						if ((cashIn500 <= this.currency500) && (cashIn200 <= this.currency200) && (cashIn100 <= this.currency100)) {
////							bank.withdraw(accountNumber, amount);
//							account.setBalance(account.getBalance()-amount);
//							this.currency500 -= cashIn500;
//							this.currency200 -= cashIn200;
//							this.currency100 -= cashIn100;
//							
//							System.out.println("Pls collect cash");
//							break;
//						} else {
//							System.out.println("Invalid");
//						}
//					}
//				}
//			}
//		}
//	}
//	
//
//	
//	public void dispense(int accountNumber, int amount) {
//	    Account accounts[] = bank.getAccounts();
//
//	    for (Account account : accounts) {
//	        if (account.getAccountNumber() == accountNumber) {
//	            if (account.getBalance() >= amount) {
//	                int remainingAmount = amount;
//
//	                int cashIn500 = Math.min(remainingAmount / 500, this.currency500);
//	                remainingAmount -= cashIn500 * 500;
//
//	                int cashIn200 = Math.min(remainingAmount / 200, this.currency200);
//	                remainingAmount -= cashIn200 * 200;
//
//	                int cashIn100 = Math.min(remainingAmount / 100, this.currency100);
//	                remainingAmount -= cashIn100 * 100;
//
//	                if (remainingAmount == 0) {
//	                    account.setBalance(account.getBalance() - amount);
//	                    this.currency500 -= cashIn500;
//	                    this.currency200 -= cashIn200;
//	                    this.currency100 -= cashIn100;
//
//	                    System.out.println("Please collect cash: " +
//	                            cashIn500 + " x 500, " +
//	                            cashIn200 + " x 200, " +
//	                            cashIn100 + " x 100");
//	                } else {
//	                    System.out.println("ATM cannot dispense the exact amount with available notes");
//	                }
//	            } else {
//	                System.out.println("Insufficient balance");
//	            }
//	        }
//	    }
//	}
//	
//	public void dispense(int accountNumber, int cashIn500, int cashIn200, int cashIn100) {
//	    Account accounts[] = bank.getAccounts();
//
//	    for (Account account : accounts) {
//	        if (account.getAccountNumber() == accountNumber) {
//	            int amount = (500 * cashIn500) + (200 * cashIn200) + (100 * cashIn100);
//
//	            if (account.getBalance() >= amount) {
//	                if ((cashIn500 <= this.currency500) && (cashIn200 <= this.currency200) && (cashIn100 <= this.currency100)) {
//	                    account.setBalance(account.getBalance() - amount);
//	                    this.currency500 -= cashIn500;
//	                    this.currency200 -= cashIn200;
//	                    this.currency100 -= cashIn100;
//
//	                    System.out.println("Please collect cash: " +
//	                            cashIn500 + " x 500, " +
//	                            cashIn200 + " x 200, " +
//	                            cashIn100 + " x 100");
//	                } else {
//	                    System.out.println("ATM doesn't have enough notes");
//	                }
//	            } else {
//	                System.out.println("Insufficient balance");
//	            }
//	            break;
//	        }
//	    }
//	}
	
}
