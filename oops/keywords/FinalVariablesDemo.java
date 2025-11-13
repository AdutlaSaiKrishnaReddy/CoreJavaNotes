package com.java.oops.keywords;

/* final keyword is used for declaring a variable with constant value and the value assigned is not changed.
 * 
 * final keyword is used for the following:
 * 1) variables
 * 2) methods
 * 3) classes
 * 
 * Let's discuss about the variables.
 * 
 * Types of variables: 
 * 
 * 1) local variable: local variables are that are having a block scope.
 * 					  These must be initialized while declaring or can assigned before performing any operations.
 * 
 * 2) non-static variables: These are variable declared outside methods without  static keyword.
 * 							These variables get the default values.
 * 
 * 3) static variables: These are variable declared outside methods without  static keyword.
 * 						These variables get the default values.
 * 
 *  *** Note: default values are not given to instance and static variables, 
 *            developer need to assign the values is mandatory.
 *            
 *  possible errors:
 *  
 *  if not assigning values to static and non static variables:- The blank final field surname may not have been initialized.
 *  reassigning values for any type of methods:- The final variable a may already have been assigned
 * 
 * 
 * 
 */

public class FinalVariablesDemo {
	
	// no of ways for assigning values for non static variables
	// 1) directly assigning values.
	// 2) by using non static block.
		
	final static String surname="Adutla";
	final static String panNo;
		
	static {
		panNo = "xxxxx1234x";
	}
		
	
	// no of ways for assigning values for non static variables
	// 1) directly assigning values.
	// 2) by using non static block.
	// 3) by using constructor.
	
	final String name = "Krishna";
	final int id;
	{
		id = 31651;
	}
	final int accountNo;
	
	FinalVariablesDemo(int accountNo){
		this.accountNo = accountNo;
	}
	
	
	
	public static void main(String[] args) {
		
		final int a;
		a = 35;
		
		FinalVariablesDemo acc1 = new FinalVariablesDemo(1234567);
		System.out.println(acc1.accountNo);
		
		System.out.println(a);
		
	}
}
