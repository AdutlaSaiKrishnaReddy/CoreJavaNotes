package com.java.oops.keywords;


/*
 * <--- abstract --->
 * 1) it is a keyword used to make a class or method abstract.
 * 2) if any method is incomplete you need to declare that method as an abstract and must ends with semicolon(;).
 * 3) if any class contains abstract method you should declare that class as a abstract class.
 * 4) if any class is abstract then you can't create a object of that class.
 * 5) if any class doesn't contain any abstract methods still you can make that class as an abstract class.
 * 6) static methods are always complete methods. so, can't be abstract methods.
 * 7) if any class contains only static members you can declare that class as an abstract class(optional).
 * 8) you can override abstract methods in subclasses.
 * 8) sub classes of an abstract classes are not mandatorily abstract. these are rules that explain this line.
 * 		case - i) if subclass doesn't implement all the abstract methods of parent abstract class then subclass must be declared abstract.
 * 		ii) if subclass implements all the abstract methods of parent class then it can be concrete (non-abstract) class.
 * 
 *  9) complete methods are also known as concrete methods.
 *  10) incomplete methods are also known as abstract methods
 * 
 * 
 * 
 */

abstract class Teacher{
	
	abstract void demo();
	
}

// case - i
abstract class Student2 extends Teacher{
	
}


//case - ii
class Student extends Teacher{
	@Override
	void demo() {
		System.out.println("This is abstract method implemetation");
	}
	
	void print() {
		System.out.println("This is not overriden method");
	}
}



public class AbstractDemo {
	
	public static void main(String[] args) {
		
		// Student2 st2 = new Student2(); -> error due to can't create object to abstract class.
		
		Teacher t = new Student();
		t.demo();                      // -> can create an object of type abstract class by up-casting and can access only override methods.
		// t.print();                  -> can't access not override methods.
	}
}
