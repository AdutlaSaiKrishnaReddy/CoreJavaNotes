package com.java.oops.classandobject;

public class Car {

	String color;
	String brand;
	int speed;

	void drive() {
		System.out.println(brand + " car is driving at " + speed + " km/h.");
		
	}

	void brake() {
		System.out.println(brand + " car has applied brakes.");
	}

	void honk() {
		System.out.println(brand + " car is honking ");
	}
	
	

	public static void main(String[] args) {
		Car obj1 = new Car();      // creation of object.
		obj1.color = "black";      // accessing properties using reference variable of "car" object. 
		obj1.speed = 220;
		obj1.brand = "BMW";
		
		obj1.drive();             // accessing behaviors of "car" object.
		obj1.brake();
		obj1.honk();
		
		Car obj2 = new Car();
		obj2.color = "white";
		obj2.speed = 130;
		obj2.brand = "Toyota";
		obj2.drive();             
		obj2.brake();
		obj2.honk();
		
	}

}
