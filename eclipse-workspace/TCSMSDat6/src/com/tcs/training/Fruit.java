package com.tcs.training;

public enum Fruit {
	APPLE("Shimla"),MANGO("Kashmir"),BANANA("Gorakhpur"),LICHI("Muzaffarpur");
	
	private String origin;
	
	private Fruit(String origin) {
		this.origin = origin;
	}

	public String getOrigin() {
		return origin;
	}

	
}
