package com.tcs.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestCollections {

	public static void main(String[] args) {
		
		ArrayList list = new ArrayList<>();
//	    Collections.synchronizedList(list);
		list.add(Integer.valueOf(245));
		list.add("String");
		list.add(new Double(10.10));
		list.add(Arrays.asList(1,2,3,4));
		
		System.out.println(list.size());
		System.out.println(list);
		//Collections.sort(list);
		
		for(Object obj : list) {
			if(obj instanceof Integer) {
				Integer in = (Integer)obj;
				System.out.println(in.toBinaryString(in));
			}
			else if(obj instanceof String) {
				String str = (String)obj;
				System.out.println(str.endsWith("ing"));
			}
			else if(obj instanceof List) {
				List list1 = (List)obj;
				System.out.println(list1.size());
			}
		}
	}

}
