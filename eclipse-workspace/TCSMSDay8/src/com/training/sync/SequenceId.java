package com.training.sync;

public class SequenceId {
	
	volatile private int serialId;
	
//	synchronized public void increment() {
//		serialId++;
//		//System.out.println(this.serialId);
//	}
//	
	 synchronized public void increment() {
	 
			 serialId++;
		System.out.println("Serial id "+serialId);
		
	}
	
	public int getSerialId() {
		return this.serialId;
	}
}
