package com.tcs.training.records;

public record Employee(int empno,String empname,double empslary) {
	
	public Employee {
		if(empslary < 0) {
			throw new IllegalArgumentException("slalry cant be negative");
		}
	}
}
