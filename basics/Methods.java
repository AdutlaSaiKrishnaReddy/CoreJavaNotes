package com.java.basics;

import java.util.Scanner;



public class Methods {
	
	/* This class contains different Method signatures:
	   → Number of parameters.
       → Type of the parameters.
       → Order of the parameters.
*/
	
	protected static void display() {           // user-defined methods.  
		System.out.println("Krishna Reddy");
	}
	
	static void display(String name,int age) {
		System.out.println(name+" "+age);
	}

	static void display(int age,String name) {
		System.out.println(age+" "+name);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		display();
		String name = sc.nextLine();
		int age = sc.nextInt();
		display(name,age);
		display(age,name);
		System.out.println(Math.sqrt(1024)); // pre-defined methods or built-in methods.
	}
}
