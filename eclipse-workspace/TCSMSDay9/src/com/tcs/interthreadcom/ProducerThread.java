package com.tcs.interthreadcom;

public class ProducerThread extends Thread{
	
	String name;
	Inventory inventory;
	
	public ProducerThread(String name,Inventory inventory) {
		super();
		this.name = name;
		this.inventory = inventory;
	}
	
	@Override
	public void run() {
		inventory.producer();
	}

}
