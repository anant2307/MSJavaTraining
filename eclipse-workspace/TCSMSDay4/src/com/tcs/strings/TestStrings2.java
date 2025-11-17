package com.tcs.strings;

public class TestStrings2 {
	public static void main(String[] args) {
		
		//strings are immutable in java -  Ubuquitous
		//can we write an immutable class in java ? Yes
		// strings are not thread safe
	
		String str = new String("Hello world");
		String str1 = str.replace("world", "java");
		System.out.println(str);
		System.out.println(str1);
		System.out.println("java25".length());
		
		String s = "Welcome"; 
		String s1 = "Welcome";
		System.out.println("Result:== "+s==s1);
		System.out.println("Result Equal:" +s.equals(s1));
		
		String s2 = new String("Welcome").intern();
		String s3 = new String("Welcome");
		System.out.println("Result: " +s2==s3);
		System.out.println("Result Equal:" +s2.equals(s3));
		
		System.out.println(s==s2);
		
		
	
		
		
		
		
	}
}
