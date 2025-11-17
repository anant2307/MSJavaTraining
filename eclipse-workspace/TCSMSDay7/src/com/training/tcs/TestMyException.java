package com.training.tcs;

public class TestMyException {
	
	public static void main(String[] args) throws MyCheckedExcemption {

        throw new MyCheckedExcemption("cannot process request");

//		try {
//			MyException ex = new MyException("cannot process request");
//			throw ex;
        
//		} catch (MyException e) {
//			System.err.println(e.getMessage());
//			e.printStackTrace();
//		}
	}
}
