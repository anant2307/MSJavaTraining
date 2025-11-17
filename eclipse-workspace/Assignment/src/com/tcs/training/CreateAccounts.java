package com.tcs.training;

public class CreateAccounts {
	public static void main(String[] args) {
		
		
		Bank bank = new Bank();
		Account a1 = new Account(201, 10000, "Adams");
		bank.addAccount(a1);
		UPI upi = new UPI(bank,a1,500);
		
		NetBanking netBanking = new NetBanking(bank,a1,1000);
		ATM atm = new ATM(bank,a1,2000);
//		Account a2 = new Account(202, 700, "John");
//		bank.addAccount(a2);
//		
//		Account a3 = new Account(203, 13000, "Evans");
//		bank.addAccount(a3);
//		
//		Account a4 = new Account(204, 400, "Peter");
//		bank.addAccount(a4);
//		
//		Account a5 = new Account(205, 10, "Henry");
//		bank.addAccount(a5);
		
//		Account a6 = new Account(206, 4000, "Kevin");
//		bank.addAccount(a6);
		
//		double result = bank.deposit(203, 2000);
//		if (result != -1) {
//			System.out.println("New balance "+ result);			
//		} 
		
		upi.start();
		netBanking.start();
		atm.start();
//		double res = bank.balanceEnquiry(204);
//		if (res != -1) {
//			System.out.println("Balance: "+ res);
//		} else {
//			System.out.println("Incorrect Account Number");
//		}
//		
//		double result_2 = bank.withdraw(203, 20000);
//		System.out.println("New balance "+ result_2);
		
//		ATM atm = new ATM(bank, 701, "Whitefield", true, 500, 300, 200);
//		atm.dispence(203, 10000, 10, 10, 30);
		
	}
}

