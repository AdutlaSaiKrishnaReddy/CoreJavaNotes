package com.java.accessmodifiers.p1;

public class Student{

	public static void displayFirstName(String first_name) {
		System.out.println(first_name);
	}
	
	protected static void displayMobileNo(String mobile) {
		System.out.println(mobile);
	}
	
	static void displayMarks(int marks) {
		System.out.println(marks);
	}
	
	private static void displayPassword(String password) {
		System.out.println(password);
	}
	
	public static void main(String[] args) {
		displayFirstName("Krishna");
		displayMobileNo("1234567890");
		displayMarks(95);
		displayPassword("kasbjbsfas");
	}
}
