package com.tcs.training;

import javax.security.auth.login.AccountNotFoundException;

public class Bank{

	
	private Account accounts[] = new Account[5];
	int index = -1;
	
	
	public Bank() {
		
	}
	
	public Bank(Account[] accounts) {
		this.accounts = accounts;
	}
	
	public Account[] getAccounts() {
		return accounts;
	}
	
	public void addAccount(Account acc) {
		if (index >= accounts.length-1) {
			throw new IndexOutOfBoundsException("We cant add more accounts");
		} else {
		this.accounts[++index] = acc;
		}
	}
	
	synchronized public double deposit(int accountNumber, double amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("Ammount cant be negative");
		} else {
		double newbal = 0.0;
		for (Account acc: accounts) {
			if (acc != null && acc.getAccountNumber() == accountNumber) {
				acc.setBalance(acc.getBalance() + amount);
				newbal = acc.getBalance();
				break;
			}
		}
		System.out.println("Deposited new Balance :"+ newbal);
		return newbal;
		}
	}
	 synchronized public double withdraw(int accountNumber, double amount) throws AccountNotFoundException {
	    for (Account acc : accounts) {
	        if (acc != null && acc.getAccountNumber() == accountNumber) {
	            if (acc.getBalance() >= amount) {
	                acc.setBalance(acc.getBalance() - amount);
	                System.out.println("Withdrawal successful. New balance: " + acc.getBalance());
	                return acc.getBalance();
	            } else {
	                System.out.println("Insufficient balance.");
	                return acc.getBalance();
	            }
	        }
	    }
	    throw new AccountNotFoundException("Account is not avilable in the system");
	}
	
	public double balanceEnquiry(int accountNumber) {
		double balance = -1;
	    for (Account acc : accounts) {
	        if (acc != null && acc.getAccountNumber() == accountNumber) {
	        		balance = acc.getBalance();
	                break;
	            } 
	        
	        }
	    return balance;
	}
	
	
}

