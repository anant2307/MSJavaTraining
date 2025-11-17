package com.tcs.training;

public class TsetPQ {

	public static void main(String[] args) {
		
		Q q = new Q();
		q.method(0, 0);
		
		P p = q; // checking 'is a' relationship is there  
		String result = p.method(0, 0);
		System.out.println(result);
		
		//one method multiple implementations - one interface different instances
		//there should be one or more common methods in all the classes 
		// assign sub class object to super class reference
		//then call the common method
		// when do the above arrangement , the selection is differed to runtime or we sat that the method is dynamic dispatched(dynamic method dispatch)
		// this gives us runtime ploymorphism
		// overridden methods are dynamically dispatched - hence the runtime polymorphism overloaded methods are statically dispatched - as the binding happens at compile time
		
	}

}
