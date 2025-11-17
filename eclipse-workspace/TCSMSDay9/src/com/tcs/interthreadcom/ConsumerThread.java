package com.tcs.interthreadcom;

public class ConsumerThread extends Thread{
	
	String name;
	Inventory inventory;
	public ConsumerThread(String name, Inventory inventory) {
		super();
		this.name = name;
		this.inventory = inventory;
	}
	
	
	@Override
	public void run() {
		inventory.consumer();
	}

}
