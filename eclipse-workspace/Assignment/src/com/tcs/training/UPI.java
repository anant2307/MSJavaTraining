package com.tcs.training;

import javax.security.auth.login.AccountNotFoundException;

public class UPI extends Thread {
	
	Bank b ;
	Account a;
	double balance;
	public UPI(Bank b,Account a, double balance) {
		this.b = b;
		this.a = a;
		this.balance = balance;
	}
	
	@Override
	public void run() {
		try {
			for(int i = 0; i < 3 ; i++) {
				//System.out.println("UPI: "+i);
			b.withdraw(a.getAccountNumber(),balance);
			}
			//System.out.println(b.balanceEnquiry(a.getAccountNumber()));
		} catch (AccountNotFoundException e) {
		
			e.printStackTrace();
		}
	}
}
