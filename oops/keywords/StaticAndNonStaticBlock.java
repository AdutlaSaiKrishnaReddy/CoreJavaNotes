package com.java.oops.keywords;


/* static and non static blocks:
 * 
 * These are block of codes which are declared in {} that are executed automatically 
 * - static block is declared using static keyword 
 * - not static block is declared without using any keyword.
 * 
 * loading of these blocks:
 * > static block -> Executed once when the class is loaded into memory (before any object is created).
 * 					 All static blocks are executed before any other blocks in classes. 
 * 
 * > non static blocks -> Executed every time an object is created, before the constructor.
 * 
 * *** Note: if there are no of blocks then they are executed in the order of their declaration
 *     
 */

class Demo{
	static{
		System.out.println("static block-2->1");
	}
	
	{
		System.out.println("non static block-2");
	}
	
	static {
		System.out.println("static block-2->2");
	}
	
	Demo(){
		System.out.println("Constructor");
	}
}


public class StaticAndNonStaticBlock {

	static {
		System.out.println("static block-1");
	}
	
	public static void main(String[] args) {
		System.out.println("Main starts");
		Demo d = new Demo();
		System.out.println("Main Ends");
	}
}
