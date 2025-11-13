package com.java.oops.constructorchaining;

/*
 * Constructor chaining is the process of calling one constructor from another constructor.
 * This can be done in two ways:
 * 1. Constructor chaining within the class is also called "this calling" done using - this().
 * 	  → this() calls another constructor in the same class.
 * 
 * 2. Constructor chaining from child class to parent class is also called "super calling" done using - super().
 * 	  → super() calls constructor in the parent class.
 * 
 *  *** Rules for constructor chaining:-
 *  1) this() or super() must be the first line of the constructor.
 *  
 *  
 *  *** keys points:
 *  1) if super() is not written explicitly, the compiler handles the constructor chaining by adding super() as first line.
 *  2) while performing inheritance constructor chaining must be done. 
 * 
 */

class Manager{
	
	public Manager() {
		this(100);
		System.out.println("No Parametized Parent class constructor");
	}
	
	public Manager(int a) {
		System.out.println("Parameterized constructor");
	}
}

public class Employee extends Manager{
	
	public Employee() {
		System.out.println("No parameterized Child class constructors");
	}
	
	public Employee(int a) {
		this("Krishna",31651);
		System.out.println("int parametrized child class constructor");
	}
	
	public Employee(String name, int id) {
		this();
		System.out.println("String, int parametrized child class constructor");
	}

	public static void main(String[] args) {
		System.out.println("Main Starts");
		Employee emp = new Employee(31651);
		System.out.println("Main Ends");

	}

}
