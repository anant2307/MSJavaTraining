package com.training.tcs.threads;


public class MyThread extends Thread{
	
	//A thread class provides an entry point to a thread vial run() method 
	//The run() method contains the code that constitutes the new thread
	
	String name;
	MyThread(String name){
		this.name = name;
	}
	@Override
	public void run() {
		for(int i = 0;i < 5; i++) {
			//System.out.println("Thread is running "+ Thread.currentThread().getName()+" "+i);
			//super.run();
			System.out.println(this.name+"---> "+i );
		}
	}
}
