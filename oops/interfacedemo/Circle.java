package com.java.oops.interfacedemo;

public class Circle implements Shape {

	int radius;
	
	Circle(int radius){
		this.radius = radius;
	}
	
//	@Override
//	void createShape() {
//		
//	}
	
	@Override
	public void describeShape() {              
		System.out.println("Circle has 0 sides");
	}
	
	@Override
	public double area() {
		return Math.PI*radius*radius;
	}
	
	/*
	 The default method describeShape must be declared as public in the implementing class,
	 because all interface methods are implicitly public, and when overriding them in a class,
	 the access modifier cannot be reduced.
	 */
}
