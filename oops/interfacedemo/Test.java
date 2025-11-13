package com.java.oops.interfacedemo;

public class Test {

	public static void main(String[] args) {
		
		Shape s1 = new Circle(10);
		Shape.createShape(); //  accessing static method of shape interface.
		// s1.createShape(); // can't access static methods using objects.
		s1.describeShape();
		System.out.println(s1.area());
		
		System.out.println();
		
		Shape s2 = new Square(4);
		Shape.createShape();
		s2.describeShape();
		System.out.println(s2.area());

	}

}
