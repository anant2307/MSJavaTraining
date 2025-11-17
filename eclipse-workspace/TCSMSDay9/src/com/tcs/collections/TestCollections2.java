package com.tcs.collections;

import java.util.*;

public class TestCollections2 {

	public static void main(String[] args) {
		
		List<String> colour = new ArrayList<>();
		
		ArrayList<String> al = new ArrayList<>();
		
		colour.addAll(Arrays.asList("green","blue","black","yellow","red","white"));
		System.out.println(colour);
		
//		HashSet<Collection> hs = new HashSet<>();
//		hs.add(colour);
		
		Collection coll = colour;
		boolean result = colour.containsAll(coll);
		System.out.println(result);
		
		List<String> fruits = Arrays.asList("Apple","Orange","Kiwi","Graphes","Mango");
		result = colour.containsAll(fruits);
		System.out.println(result);
		
		colour.addAll(fruits);
		System.out.println(colour);
		List<Integer> l1 =Arrays.asList(1, 2, 3, 4);

		
		List<Integer> l2 =Arrays.asList(1, 2, 3, 4);
 
		
		result = l1.retainAll(l2); 
		//if all element are same it give false else gives true
		
		System.out.println(result);
		System.out.println(l1);
		
		System.out.println("------------------------------------------------");
		
		result = colour.removeAll(fruits);
		System.out.println(result);
		System.out.println(colour);
		
		List l3 = colour.subList(0, 3);
		System.out.println(l3);
		
		int[] data = {1,2,3,4,5,6,7,8,9,10};
		
		
		
		
		
	}

}
