package com.javaproject;

class shape{
	void area() {
		System.out.println("Calculation of sahpe");
	}
}
class circle extends shape{
	double radius = 5;
	
	void area() {
		double result = 3.14 * radius * radius;
		System.out.println("area of rectangle: " + result);
	}
}

public class Circle{
	public static void main(String[] args) {
		
		Circle c = new Circle();
		c.area();
		
		Rectangle r = new Rectangle();
		r.area();
		
	}

}
