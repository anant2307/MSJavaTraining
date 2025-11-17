package com.tcs.collections;

import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

public class TestCHM {

	public static void main(String[] args) {

		ConcurrentHashMap<String, String> cHashMap = new ConcurrentHashMap<>();

		cHashMap.putIfAbsent("one", "Apple");
		cHashMap.putIfAbsent("two", "Samsung");
		cHashMap.putIfAbsent("three", "BlackBerry");
		cHashMap.putIfAbsent("four", "Nokia");
		cHashMap.putIfAbsent("five", "Motorola");
		cHashMap.putIfAbsent("eon", "Mac");

		System.out.println(cHashMap.size());
		System.out.println(cHashMap);

		cHashMap.replace("five", "something");
		System.out.println(cHashMap);

		cHashMap.replace("eon", "M", "Macintosh");
		System.out.println(cHashMap);
		
		
//		cHashMap.replace("eon", null);
//		System.out.println(cHashMap);
		
		
		//System.out.println(cHashMap.getOrDefault("eon", "Mac"));
		
		

	}

}
