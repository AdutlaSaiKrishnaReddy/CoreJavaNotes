package com.java.oops.polymorphism.compiletime;

public class Calc {

	int add(int a, int b) {
		return a+b;
	}
	
	double add(double a, double b) {
		return a+b;
	}
	
	// Here Compiler decides which add method to call based on type of arguments
	public static void main(String[] args) {
		Calc c = new Calc();
		System.out.println(c.add(5,8));            
		System.out.println(c.add(10.5, 12.6));
	}
}
