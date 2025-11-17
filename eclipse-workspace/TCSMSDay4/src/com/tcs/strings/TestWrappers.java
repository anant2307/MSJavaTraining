package com.tcs.strings;

public class TestWrappers {
	

	public static void main(String[] args) {
		
		
		
		int i = new Integer(100); //Boxing
		Integer j = i;            //Unboxing
		
		@SuppressWarnings("removal")
		Integer k = new Integer(200);
		
		int m = k;
		
		int l = 10;
		k = l;
		
		String s = l + "";
		
		int x = Integer.parseInt(s);
		
		
		Integer p2 = Integer.valueOf(s); //String to wrapper
		String sp2 = p2.toString(); //Wrapper to String
		String s2 = s.valueOf(100);
		
		
		
		
		
	}
}
