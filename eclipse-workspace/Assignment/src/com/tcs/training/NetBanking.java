package com.tcs.training;

import javax.security.auth.login.AccountNotFoundException;

public class NetBanking extends Thread {
	
	Bank b ;
	Account a;
	double balance;
	public NetBanking(Bank b,Account a, double balance) {
		this.b = b;
		this.a = a;
		this.balance = balance;
	}
	
	@Override
	public void run() {
		try {
			for(int i = 0; i < 3 ; i++) {
				//System.out.println("NetBanking: "+i);
				b.withdraw(a.getAccountNumber(),balance);
				}
		} catch (AccountNotFoundException e) {
		
			e.printStackTrace();
		}
	}
}
