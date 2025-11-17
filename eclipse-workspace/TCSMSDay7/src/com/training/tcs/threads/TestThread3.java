package com.training.tcs.threads;

public class TestThread3 {
	
	
	public static void main(String[] args) {
		
		System.out.println("stated main thread");
		
		System.out.println(Thread.currentThread().getPriority());

		
		MyThread t1 = new MyThread("T1");
		t1.start();
		
		try {
			t1.join(); // main is calling join on T1
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
		MyThread t2 =  new MyThread("T2");
		t2.start();
		
		try {
			t2.join();
		} catch (InterruptedException e) {
	
			e.printStackTrace();
		}
		for (int i = 101; i <= 105; i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
		}
		
		System.out.println("Exiting main....");
	}
}
