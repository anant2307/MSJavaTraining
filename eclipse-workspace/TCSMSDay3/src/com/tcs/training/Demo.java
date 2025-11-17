package com.tcs.training;

public class Demo {
	
	
	
	public class InnerDemo{
		public void method() {
			System.out.println("from method()");
		}
	}
	
	public static class InnerStatic{
		public void medthod2() {
			System.out.println("from method2()");
		}
	}
	
	private static String connection;
	
//	static void Demo() {
//		
//	}
	
	//constructor can't make static
	public static void setConnection(String s) {
	      connection = s;
		
	}
	public static String getConnection() {
		return connection;
	}
	
	
	static {
		connection = "Initial COnnection";
		System.out.println("from anonmous static block");		
	}
	
	{
		System.out.println("from anonmous non static block");
	}
	
	
	//static methods can't access the non static methods or any variables 
	//static members are allocated memory during class being used or created (every class loaded by java class loader when they are used or reference first time in the main or some other methods)
	// the instance members are allocated memory only when the object of the class is created i.e the reason why static methods can't access the instance variable or methods
}
