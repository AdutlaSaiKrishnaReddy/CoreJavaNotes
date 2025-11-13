package com.java.oops.keywords;


/* final keyword can also be used for the methods and classes.
 * 
 * final keyword for methods:
 * 1) using final keyword for methods restricts the methods from being overriding.
 * 2) abstract methods can't be declared with final keyword.
 * 	  because abstract methods must be overridden and final methods can't be overridden
 * 	  to solve this abstract methods can't be final.
 * 
 * 3) final can be used for both static and non static methods.
 * 
 * final keyword with classes:
 * 1) using final keyword for the classes restricts that class from participating in inheritance.
 * 2) final class is it's last sub class.
 * 
 * 3) final class can inherit the properties of the other class can override the methods from parent class.
 * 4) we can can use the methods but can't override that final class methods.
 * 5) abstract class also can't be declared with final. 
 * 	  because abstract classes will be involved in inheritance and final class will not involve in inheritance.
 * 
 */



class GermanCars{
	void printDetails() {
		System.out.println("printing german car details");
	}
}

final class BMW extends GermanCars{
	void printDetails(){
		System.out.println("printing BMW car details");
	}
}


class Car{
	
	final static  void printDetails() {
		System.out.println("printing car details");
	}
	
	final void printDetails(int n) {
		System.out.println("Printing "+n+" car details");
	}
}

class Mahindra extends Car{ 
	
//	@Override
//	void printDetails() {
//		System.out.println("Printing Mahindra car details");
//	}
	
}



public class FinalMethodsAndClassesDemo {

	public static void main(String[] args) {
		Car c = new Mahindra();
		Car.printDetails();
		c.printDetails(10);
		
		BMW b = new BMW();
		b.printDetails();
	}
}
