package com.tcs.training;

public class Q extends P{
	int a = 20;
	
	Q(){
		System.out.println(super.a + this.a);
	}
	
	Q(int a,int b){
		//super(a);
		this();
		System.out.println(super.a + this.a);
	}
	
	// method signature means method name + no of parameters + types of parameters + order of parameters  
	@Override
	String method(int d, int e){
		return d+e+" Q";
	}
	
	public String method2() {
		return "null 11";
	}
}
