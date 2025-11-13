package com.java.oops.constructorchaining;


/*
 * Recursive constructor invocation Child() error may occur in following conditions.
 * 
 * 1. constructor calling itself i.e., recursion not possible in constructors.
  		public Child(){
  			this()
 		}
  
 * 2. constructor chaining forming a circle i.e., this()→this(10)→this("krishna",31651)→this().
 * 
 	    public Child() {
			this(10);
			System.out.println("no parameterized constructor");
		}
	
		public Child(int n) {
			this("Krishna", 31651);
			System.out.println("int parametrized constructor constructor");
		}
	
		public Child(String name, int id) {
			this();
			System.out.println("String, int parametrized constructor constructor");
		}
 * 
 */

 
 

public class Child {

	public Child() {
		this(10);
		System.out.println("no parameterized constructor");
	}
	
	public Child(int n) {
		this("Krishna", 31651);
		System.out.println("int parametrized constructor constructor");
	}
	
	public Child(String name, int id) {
		System.out.println("String, int parametrized constructor constructor");
	}
	
	public static void main(String[] args) {
		
		System.out.println("Main starts");
		Child ch = new Child();
		System.out.println("Main Ends");
	}

}
