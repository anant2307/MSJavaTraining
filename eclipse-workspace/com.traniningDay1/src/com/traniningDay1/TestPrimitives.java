package com.traniningDay1;

public class TestPrimitives {
	
	static void method(int a ,int b) {
		System.out.println(a+b);
	}
	static void method(long a ,int b) {
		System.out.println(a-b);
	}
	static void method(long a ,long b) {
		System.out.println(a*b);
	}
	public static void main(String[] args) {
		byte b = 10;
		final int i = 10;
		//b = (byte)i;
		//b = i;
		int j = b;//widening and its is implicit in java
		// types and expiration 
		
		byte c = 10;
		short s = (short)((int)b + (int)c); //conversion context
		//while evaluating number expression , all the operands are promoted to widest type
		//in the expression and the result will be in widest type , so the LHS should of the widest type 
		// or the wider type the expression is always evaluated minimum on int type or wider
		System.out.println("Short : "+s);
		
		char ch = 65;
		System.out.println(ch);
		
		String str = '%' + 5 + "TCS";
		System.out.println(str); // its checking from left to right which is dominante one it converts that to other one like here "%" will gets converts to int ie its ascii value
		
		str = "TCS" + '%' + 5;
		System.out.println(str);// here the domination is '%' and its start with string so string will be domination one
		
		int x = 10;
		long y = 10;
		method((int)x,(int)y);//primitives same or wider
		
		Integer z = null;
		System.out.println(z.MIN_VALUE);
		System.out.print(z.MAX_VALUE);
		
	}
}
