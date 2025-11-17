package com.training.sync;

public class TestSync {
	
	
	public static void main(String[] args) {
		
		
		System.out.println("Main Started....");
		
		SequenceId sid = new SequenceId();
		
		DBClient db = new DBClient("DB",sid);
		FileClient fc = new FileClient("FC",sid);
		
		db.start();
		fc.start();
		
		
		
		System.out.println("exited main......");
	}
}
