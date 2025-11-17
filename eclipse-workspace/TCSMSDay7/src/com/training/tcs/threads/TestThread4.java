package com.training.tcs.threads;

public class TestThread4 {
	
	
	public static void main(String[] args) {
		
		System.out.println("stated main thread");
		
		System.out.println(Thread.currentThread().getPriority());

		
		MyThread t1 = new MyThread("T1");
		t1.start();
		//t1.yield();
		Thread.yield();
		
		for (int i = 101; i <= 120; i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
		}
		
		
		
		System.out.println("Exiting main....");
	}
}
