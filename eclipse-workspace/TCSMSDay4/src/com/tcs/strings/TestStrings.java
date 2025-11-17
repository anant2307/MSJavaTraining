package com.tcs.strings;

import java.util.Iterator;

public class TestStrings {
	
	
	public static void main(String[] args) {
		
		String str = new String("Hola");
		System.out.println(str.length());
		
		String str1 = new String(str);
		
		char[] chars = {'a','p','p','l','e'};
		String str2 = new String(chars);
		System.out.println(str2);
		
		byte[] bytes = {65,69,77,81,88,80,68,79,66};
		String str3 = new String(bytes);
		System.out.println(str3);
		
		String str4 = new String(bytes,2,3);
		System.out.println(str4);
		
		String str5 = new String("NewMan@2307");
		String str6 = new String(str5);
		boolean result = str5 == str6;
		System.out.println(result);
		System.out.println(str5.equals(str6));
		int position = str5.indexOf("@");
		System.out.println(position);
		String sub = str5.substring(1, 4);
		System.out.println(sub);
		sub = str5.substring(str5.indexOf("@"));
		System.out.println(sub);
		
		String str7 = new String("    Hello world     ");
		System.out.println(str7);
		//str7 = str7.strip();
		str7 = str7.trim();
		System.out.println(str7);
		
		String str8 = new String();
		boolean result1 = str8.isBlank();
		System.out.println(result1);
		System.out.println(str8.isEmpty());
		
		System.out.println("----------------------------------------------------------");
		String s1 = new String("Mapple");
		String s2 = new String("Apples");
		int val = s2.compareTo(s1);
		System.out.println(val);
		System.out.println("----------------------------------------------------------");
		String s3 = new String("Are you sleeping brother John");
		String[] words = s3.split(" ");
		for(String s : words) {
			System.out.println(s);
		}
		
		
		
	}
}
