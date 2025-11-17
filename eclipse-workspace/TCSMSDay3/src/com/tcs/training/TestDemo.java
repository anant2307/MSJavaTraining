package com.tcs.training;

import static java.lang.Math.PI;


public class TestDemo {

	public static void main(String[] args) {
		
		
		System.out.println(PI);
		
		
		Demo d1 = new Demo();
		d1.setConnection("MySQL Connection");
		System.out.println(d1.getConnection());
		
		Demo d2 = new Demo();
		System.out.println(d2.getConnection());
		
		Demo.setConnection("Oracel Connection");
		System.out.println(Demo.getConnection());
		
		
		//for inner classes which are not static then we can use with super class to 
		// have the object and by using super class object we can create the object of inner class
		Demo d = new Demo();
		Demo.InnerDemo id = d.new InnerDemo();
		id.method();
		
		// but for that static inner class we can directly access the or create the instance of the object 
		Demo.InnerStatic is = new Demo.InnerStatic();
		is.medthod2();
		
		// static and private is allowed for the super class these access modifiers are not allowed
	}

}
