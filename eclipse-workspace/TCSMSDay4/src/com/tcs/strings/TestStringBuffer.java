package com.tcs.strings;

public class TestStringBuffer {
	public static void main(String[] args) {
		StringBuffer buf = new StringBuffer("Wlecome to Java");
		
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
		
		StringBuffer sb = new StringBuffer("Today is Friday");
		sb.replace(sb.indexOf("F"), sb.length(), "Wednesday");
		System.out.println(sb);
		
		StringBuffer sb2 = new StringBuffer("Tata Consumer Services");
		sb2.replace(sb2.indexOf("C"), sb2.length() - " Services".length(), "Consultancy");
		System.out.println(sb2);
		
		
		sb2.append(" Bangalore");
		System.out.println(sb2);
		
		StringBuffer sb3 = new StringBuffer("Today * is not Friday");
		sb3.delete(sb3.indexOf("n"),sb3.indexOf("F"));
		System.out.println(sb3);
		
		sb3.deleteCharAt(sb3.indexOf("*"));	
		System.out.println(sb3);
		
		//anantshukla@yahoo.com
		
		StringBuffer sb4 = new StringBuffer("anantshukla@yahoo.com");
		System.out.println(sb4.substring(sb4.indexOf("y"),sb4.indexOf(".")));
		System.out.println(sb4.substring(sb4.indexOf("c"),sb4.length()));
		
		
		
		StringBuffer sb5 = new StringBuffer("Tata");
		sb5.insert(sb5.append(" ").length(), "Consultancy Services");
		System.out.println(sb5);
		
		StringBuffer sb6 = new StringBuffer("same");
		StringBuffer sb7 = new StringBuffer("same");
		System.out.println(sb6.equals(sb7));
		
		System.out.println(sb6.toString().equals(sb7.toString()));
		
		System.out.println(sb6 == sb7);
		
	
		
		
		
	}
}
