package com.java.accessmodifiers.p1;

public class Student2 {

	public static void main(String[] args) {
		Student.displayFirstName("Charan");
		Student.displayMarks(94);
		Student.displayMobileNo("0987654321");
	  //Student.displayPassword("12czsduhuias");    → can't access this method within same package as it's access modifier is private.
	}
}
