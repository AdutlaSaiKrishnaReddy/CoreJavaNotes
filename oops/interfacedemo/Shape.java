package com.java.oops.interfacedemo;

public interface Shape {
	
	double area();
	
	static void createShape() {
		System.out.println("Creating shape");
	}
	
	default void describeShape() { 
		System.out.println("This shape has n sides");
	}
}
