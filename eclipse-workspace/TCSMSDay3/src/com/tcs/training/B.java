package com.tcs.training;

public class B extends A {
	
	int x;
	
	public B(int x) {
		super();
		this.x = x;
		System.out.println(getA() + x);
	}
	
	public B(int a, int x) {
		super(a);
		this.x = x;
		System.out.println(getA() + x);
	}
	
	B() {
		System.out.println("from B()");
	}
	
	void m1() {
		
	}
	
	void m2() {
		
		m1();
	}
	
	void calculate(int n) {
		int a = getA();
		for(int i = 1;i <= n; i++) {
			a = a/a;
		}
		super.calculate(n);
		System.out.println(a);
	}

}
