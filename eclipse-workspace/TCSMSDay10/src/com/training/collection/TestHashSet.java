package com.training.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestHashSet {
	
	public static void main(String[] args) {
		
		HashSet<Integer> ids = new HashSet<>();
		ids.add(10);
		ids.add(20);
		ids.add(30);
		ids.add(10);
		ids.add(null);
		ids.add(null);
		ids.add(null);
		System.out.println(ids);
		System.out.println(ids.contains(null));
//		ids.clear();
//		System.out.println(ids);
		
		List<Integer> list = new ArrayList<>();
		Collections.addAll(list, ids.toArray(new Integer[0]));
		System.out.println(list);
		
		
	}

}
