package com.tcs.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

public class TestLHS {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(12, 12, 54, 12, 12, 23, 32, 23);

		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>(list);
		System.out.println(linkedHashSet);

		LinkedHashSet<Integer> numberSet = new LinkedHashSet<>();

		numberSet.add(Integer.valueOf(10));
		numberSet.add(Integer.valueOf(12));
		numberSet.add(Integer.valueOf(15));
		numberSet.add(Integer.valueOf(17));
		numberSet.add(Integer.valueOf(19));
		numberSet.add(Integer.valueOf(2));
		numberSet.add(Integer.valueOf(4));
		numberSet.add(Integer.valueOf(8));
		numberSet.add(Integer.valueOf(15));

		System.out.println(numberSet.size());
		System.out.println(numberSet);

	}

}
