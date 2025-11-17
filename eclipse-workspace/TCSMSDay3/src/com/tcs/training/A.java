package com.tcs.training;

public class A {
	
	private int a = 1;
	
	A() {
		System.out.println("from A()");
	}
	
	public A(int a) {
		super();
		this.a = a;
	}
	
	public int getA() {
		return this.a;
	}
	
	public void setA() {
		this.a = a;
	}
	
	void calculate(int n) {
		for(int i = 1;i <= n;i++) {
			a = a+a;
		}
		
		System.out.println(a);
	}
	
	
	
}
