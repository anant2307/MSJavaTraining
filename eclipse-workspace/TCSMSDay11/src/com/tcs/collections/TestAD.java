package com.tcs.collections;

import java.util.ArrayDeque;
import java.util.Arrays;

public class TestAD {
	
	public static void main(String[] args) {
		
		
		ArrayDeque<Integer> aDeque = new ArrayDeque<>(Arrays.asList(25,29,65,45,12,78));
		
		aDeque.offer(45);
		aDeque.addFirst(72);;
		aDeque.addLast(89);
		System.out.println(aDeque);
		for(int i = 0; i < aDeque.size(); i++) {
			System.out.println(aDeque.poll());
		}
	}
}
