package com.tcs.collections;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Spliterator;

public class TestPQ {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pQueue = new PriorityQueue<>();
		
		pQueue.offer(Integer.valueOf(2));
		pQueue.offer(Integer.valueOf(7));
		pQueue.offer(Integer.valueOf(1));
		pQueue.offer(Integer.valueOf(6));
		pQueue.offer(Integer.valueOf(3));
		pQueue.offer(Integer.valueOf(5));
		pQueue.offer(Integer.valueOf(8));
		
/*		System.out.println(pQueue);
		
		for(int i = 0; i < pQueue.size(); i++) {
			System.out.println(pQueue.peek());
			System.out.println(pQueue.poll());
			System.out.println(pQueue.element());
			System.out.println(pQueue);
		}
*/		
		Spliterator<Integer> spliterator = pQueue.spliterator();
		

		while (spliterator.tryAdvance((Integer value) -> {
		    System.out.println(value);
		})) {


//		Iterator<Integer> iterator = pQueue.iterator();
//		
//		while (iterator.hasNext()) {
//			Integer integer = (Integer) iterator.next();
//			System.out.println(integer);
//			
//		}
		
		
	}

}
}
