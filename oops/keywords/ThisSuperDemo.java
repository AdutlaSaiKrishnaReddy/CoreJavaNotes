package com.java.oops.keywords;


/* 'this' and 'super' keywords are used for referring the objects.
 * 'this' is used to refer the current child class object.
 * 'super' is used to refer the parent class object.
 * 
 * *** Note: we can't do System.out.println(this) without creating the object. 
 * 	   Because this refers to non-static methods and to access non static methods we have to create object.
 * 
 * 
 */
class Person{
	
	String name;
	
	Person(String name){
		this.name = name;
	}
	
	void printDetails() {
		System.out.println(this.name);
		System.out.println(this); // prints the address stored current object reference variable
	}
}

class Brother extends Person{
	
	String name;
	Brother(String name){
		super("krishna");
		this.name = name;
	}
	
	void printDetails() {
		System.out.println();
		System.out.println(super.name);
		System.out.println(this);
		System.out.println(this.name);
	}
	
}

public class ThisSuperDemo {

	public static void main(String[] args) {
		
		Person p1 = new Person("Krishna");
		p1.printDetails();
		
		System.out.println();
		
		Person p2 = new Person("Charan");
		p2.printDetails();
		
		Brother b = new Brother("Charan");
		b.printDetails();
		

	}

}
