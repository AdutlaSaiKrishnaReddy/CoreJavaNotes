package com.java.strings;

public class StringBuilderDemo {

	/*
	 * > StringBuilder is class which is used to make the immutable strings to mutable.
	 * > It is not thread safe and is faster
	 * > single thread string manipulation.
	 * 
	 * > StringBuffer also have same uses cases as StringBuilder but it is thread safe, used in multi-thread string manipulation and is slower due synchronization.
	 * 
	 * 
	 */
	
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder();
		System.out.println(sb.capacity());
		sb.append("Java Programmer");
		System.out.println(sb);
		sb.insert(4, ", js ");
		System.out.println(sb);
		sb.delete(9, 16);
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
		
		
		
		System.out.println(sb.capacity());

	}

}
