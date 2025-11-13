package com.java.oops.classcasting;


/*
 *	> casting is the process of assigning one object reference variable to another class in classes concept.
 *  > There are two types of casting in classes concept:
 *  	1) up-casting (implicit casting): compiler handles the casting.
 *  	   - it is done while assigning child class object reference variable to parent type, and can only access a override methods.
 *  
 *  	2) down-casting(explicit casting): developer should handle the class.
 *  	   - it is done while assigning the parent object reference variable to child type.
 *  		 
 *  		 while doing this there is a possibility of an errors.  
 *  		 1) Type mismatch: cannot convert from Parent to Child error. can solve this error by adding cast to parent object, 
 *  						   there will be a ClassCastException.
 *  		 
 * 			 so to do down casting we should do the up casting first. 
 * 			 And assign the parent type reference object to Child reference variable by casting parent reference variable.
 *
 */


class Parent{
	 public void parentDemo(){
		 System.out.println("This is parent class method");
	 }
}

class Child extends Parent{
	
	public void childDemo() {
		System.out.println("This is a child class method");
	}
	
	@Override
	public void parentDemo() {
		System.out.println("This is child class parent class overriden method");
	}
	
}

public class CastingDemo {

	public static void main(String[] args) {
		
		Parent p = new Child();
		p.parentDemo();
		
//		Child c = (Child)new Parent(); // ClassCastException 
		
		Child ch = (Child)p;
		ch.childDemo();
		
	}
}
