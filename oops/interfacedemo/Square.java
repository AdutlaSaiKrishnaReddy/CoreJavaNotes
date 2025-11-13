package com.java.oops.interfacedemo;

public class Square implements Shape {

	int a;

	Square(int a){
		this.a = a;
	}
	
	@Override
	public void describeShape() {
		System.out.println("Square has 4 sides");
	}
	
	@Override
	public double area() {
		return a*a;
	}
	
}
