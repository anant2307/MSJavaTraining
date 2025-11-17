package com.training.tcs.threads;

import java.util.Iterator;

public class TestThread {

	public static void main(String[] args) {
	
		System.out.println("Main thread is runnig...");
		MyThread t1 = new MyThread("T1->");
		MyThread t2 = new MyThread("T2->");
//		t1.run();
//		t2.run();

	
		t1.start();
		t2.start();
		// child thread are non DEMONS threads
//		for(int i = 0;i <= 100;i++) {
//			try {
//				Thread.sleep(50);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
		
		
		System.out.println("Main thread is ending");
		
		
	}

}
