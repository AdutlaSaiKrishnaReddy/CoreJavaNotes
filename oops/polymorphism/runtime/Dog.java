package com.java.oops.polymorphism.runtime;

public class Dog extends Animal{

	@Override
	void makeSound() {
		System.out.println("Dog barks");
	}
	
	@Override
	void eat() {
		System.out.println("dog eats homely food");
	}
	
	public static void main(String[] args) {
		Dog d = new Dog();       
		d.makeSound();  			
		d.eat();
	}

}
