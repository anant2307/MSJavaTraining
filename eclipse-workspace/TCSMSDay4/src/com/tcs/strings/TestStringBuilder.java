package com.tcs.strings;

public class TestStringBuilder {
	public static void main(String[] args) {
		StringBuilder buf = new StringBuilder("Wlecome to Java");
		
		System.out.println("Length: "+ buf.length());
		System.out.println("Capacity: "+ buf.capacity());
		
		buf.append(" 2025 Edition");
		System.out.println("Length: "+ buf.length());
		System.out.println("Capacity: "+ buf.capacity());
		
		buf.setLength(80);
		buf.insert(11, "25th");
		System.out.println("Length: "+ buf.length());
		System.out.println("Capacity: "+ buf.capacity());
		
		System.out.println(buf);
		
		StringBuilder sb = new StringBuilder("Today is Friday");
		sb.replace(sb.indexOf("F"), sb.length(), "Wednesday");
		System.out.println(sb);
		
		StringBuilder sb2 = new StringBuilder("Tata Consumer Services");
		sb2.replace(sb2.indexOf("C"), sb2.length() - " Services".length(), "Consultancy");
		System.out.println(sb2);
		
		
		sb2.append(" Bangalore");
		System.out.println(sb2);
		
		StringBuilder sb3 = new StringBuilder("Today * is not Friday");
		sb3.delete(sb3.indexOf("n"),sb3.indexOf("F"));
		System.out.println(sb3);
		
		sb3.deleteCharAt(sb3.indexOf("*"));	
		System.out.println(sb3);
		
		//anantshukla@yahoo.com
		
		StringBuilder sb4 = new StringBuilder("anantshukla@yahoo.com");
		System.out.println(sb4.substring(sb4.indexOf("y"),sb4.indexOf(".")));
		System.out.println(sb4.substring(sb4.indexOf("c"),sb4.length()));
		
		
		
		StringBuilder sb5 = new StringBuilder("Tata");
		sb5.insert(sb5.append(" ").length(), "Consultancy Services");
		System.out.println(sb5);
		
		StringBuilder sb6 = new StringBuilder("same");
		StringBuilder sb7 = new StringBuilder("same");
		System.out.println(sb6.equals(sb7));
		
		System.out.println(sb6.toString().equals(sb7.toString()));
		
		System.out.println(sb6 == sb7);
		
		boolean palindrome = new StringBuilder("madam").reverse().toString().equals("madam");
		System.out.println(palindrome);
		
	
		
		
		
	}
}
