package com.java.oops.inheritance.single;

public class Test {

	public static void main(String[] args) {
		Vehicle obj = new Car();
		obj.moveForward();
		
		
		Car c = new Car();    // invokes base constructors also 
		c.moveForward();      // accessing base class methods.
	}
	
}
