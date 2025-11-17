package com.tcs.collections;

import java.util.LinkedHashSet;

import java.util.LinkedList;
import java.util.*;

public class TestLinkedList {

	public static void main(String[] args) {

		// DS Queue - FiFo -> elements are added at the rare and elements are removed
		// form the back
		// JMS Queue ? Printer,Jobs to processor
		// Stack - LiFo -> elements are added and removed from top
		// every expression evaluation happens through stack
		// compiler tokenize the code
		// array vs LinkedList :: contiguous vs sparse
		// faster vs sequential arrays / ArrqysList are faster in access
		// update ArrayList is very slow vs LinkedList is very fast

		LinkedList<String> dataLinkedList = new LinkedList<>();
		dataLinkedList.add("one");
		dataLinkedList.add("two");
		dataLinkedList.add("three");
		dataLinkedList.add("four");
		dataLinkedList.add("five");
		dataLinkedList.add(null);
		dataLinkedList.add(null);

		System.out.println(dataLinkedList.size());
		System.out.println(dataLinkedList);

		// LinkedList<String> dataLinkedList2 = dataLinkedList.reversed();

		ListIterator<String> listIterator = dataLinkedList.listIterator(); // failFast

		while (listIterator.hasNext()) {

			String string = (String) listIterator.next();
			// dataLinkedList.add(string +"modified inside iterator");
			// dataLinkedList.remove(string);

		}
		
		Iterator<String> iterator = dataLinkedList.descendingIterator();
		while (iterator.hasNext()) {
			String string = (String) iterator.next();
			System.out.println(string);
			
		}
		
		

	}

}
