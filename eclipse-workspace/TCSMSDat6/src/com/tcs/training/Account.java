package com.tcs.training;

public class Account {
	private Currency currency = Currency.DOLLAR;

	public void setCurrency(Currency currency) {
		this.currency = currency;
	}
	
}

class TestAccount{
	
	
	public static void main(String[] args) {
		Account acc = new Account();
		acc.setCurrency(Currency.RUPEE);
	}
}
