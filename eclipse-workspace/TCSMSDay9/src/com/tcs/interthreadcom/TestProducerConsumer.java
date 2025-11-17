package com.tcs.interthreadcom;

import java.util.ArrayList;

public class TestProducerConsumer {

	public static void main(String[] args) {
		
		Inventory inventory = new Inventory();
		//Inventory inventory1 = new Inventory();
		
		ProducerThread p = new ProducerThread("Producer",inventory);
		ConsumerThread c = new ConsumerThread("Consumer",inventory);
		
		c.start();
		p.start();
	}

}
