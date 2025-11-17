package com.training.tcs.threads;

public class TestThread2 {
	
	
	public static void main(String[] args) {
		
		System.out.println("stated main thread");
		
		System.out.println(Thread.currentThread().getPriority());

		
		MyThread t1 = new MyThread("T1");
		MyThread t2 =  new MyThread("T2");
		
		System.out.println(t1.getPriority());
		System.out.println(t2.getPriority());
		
		t1.setPriority(Thread.MAX_PRIORITY);
		t2.setPriority(Thread.MIN_PRIORITY);
		
		System.out.println("After assiging Priority of t1 and t2:");
		
		System.out.println(t1.getPriority());
		System.out.println(t2.getPriority());
		
		System.out.println("-----------------------------------");
		
		t1.start();
		t2.start();
		
		System.out.println("Exiting main....");
	}
}
