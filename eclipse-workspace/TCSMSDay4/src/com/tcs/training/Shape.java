package com.tcs.training;

public interface Shape extends Drawable{
	
	public static final double PI = 3.14; //global constant
	
	public abstract double area();
	public abstract double parimeter();
	public abstract String shapeName();
}
