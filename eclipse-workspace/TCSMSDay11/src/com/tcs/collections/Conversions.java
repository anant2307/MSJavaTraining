package com.tcs.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Conversions {

	public static void main(String[] args) {

		String data[] = { "apple", "dell", "windows", "lenevo", "hp" };

		Collection<String> collection = List.of(data);
		ArrayList<String> aList = new ArrayList<>(collection);
		System.out.println(aList);

		ArrayList<String> aList2 = new ArrayList<>();
		Collections.addAll(aList2, data);
		System.out.println(aList2);

		String data2[] = new String[aList2.size()];

		aList2.toArray(data2);

		for (String string : data2) {
			System.out.println(string);
		}

	}
}
