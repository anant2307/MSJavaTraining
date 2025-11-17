package com.tcs.training;

public class TestShapes {

	public static void main(String[] args) {
		
		Object obj = new Rectangle(2,4);
		//obj = new Object();
		Rectangle r = (Rectangle)obj; //down casting
		System.out.println("FIrst area: "+ r.area());
		Drawable d = new Rectangle(5,11);
		d.draw(0, 0, 3, 5);
		//d.area();   only able to call the common method since drawable and rectangle have only one common method so that only draw will work and rest not
		Rectangle r1 = (Rectangle)d;
		System.out.println("Second area: "+r1.area());
		
		Shape s1 = new Rectangle(70,80);
		if(s1 instanceof Rectangle) {
		Rectangle r2 = (Rectangle)s1;
		System.out.println("Third area: "+ r2.area());
		}
		Shape s = new Rectangle(15,20);
		s.draw(0, 0, 10, 5);
		System.out.println("Shape: "+ s.shapeName());
		System.out.println("Area: "+ s.area());
		System.out.println("Parimeter: "+ s.parimeter());
		
		Rectangle rectangle = new Rectangle(10,5);
		rectangle.draw(0, 0, 10, 5);
		System.out.println("Shape: "+ rectangle.shapeName());
		System.out.println("Area: "+ rectangle.area());
		System.out.println("Parimeter: "+ rectangle.parimeter());

	}

}
