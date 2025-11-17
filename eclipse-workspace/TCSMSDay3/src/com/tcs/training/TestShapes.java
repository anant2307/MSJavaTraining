package com.tcs.training;

public class TestShapes {

	public static void main(String[] args) {
		// Shape s = new Shape;
		
//		Shape c = new Circle(5.0);
//		System.out.println("Area of circle: "+ c.area());
//		
//		c = new Rectangle(4.0,6.0);
//		System.out.println("Area of Reactangle : "+ c.area());
//		
//		c = new Square(4.0);
//		System.out.println("Area of Square : "+ c.area());
		
		
		Shape1 s = new Triangle();
		System.out.println("Area of triangle: "+ s.area());
		s = new Rectangle(4.0,6.0);
		System.out.println("Area of Reactangle: "+ s.area());
		
	}

}
