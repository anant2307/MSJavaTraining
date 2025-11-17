package com.tcs.interthreadcom;

public class Inventory {
	
	
	private int[] stock = new int[5];
	int item = 0;
	int position=0;
	
	
	synchronized public void consumer() {
		//  System.out.println(Thread.currentThread().isAlive());
		while(position == 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
			
			for(int i = stock.length-1;i >=0; i--) {
				System.out.println(stock[i]+" consumed") ;
				position--;
			}
			
			notifyAll();
		}
		
		
	
	synchronized public void producer() {
		//System.out.println(Thread.currentThread().isAlive());

		while(position == stock.length) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
			
			
		for(int i = 0;i < 5;i++) {
			stock[i]= item + 1;
			System.out.println(item+1+" produced...");
			item++;
			position++;
		}
	    notifyAll();
		
		}
	}
 
