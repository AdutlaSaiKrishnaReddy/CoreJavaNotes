package com.java.arrays;

public class ArraysDemo {

	/* 'arrays' are logical representation of multiple homogeneous data 
	 * which are stored in contagious memory allocation(one after the other).
	 * 
	 * 'arrays' have fixed size -> once declared can't change the size i.e., doesn't grow or shrink dynamically.
	 * 
	 * basic array syntax:
	 * <datatype> <arrayname> = new <datatype>[size];
	 * 
	 * ***Note: size may be optional if we are inserting values directly while declaration
	 * 			e.x:- int[] marks = {98,75,92,98,98,95};
	 * 
	 * "Arrays" is a class which contains manipulation methods of array like searching and sorting, since 1.2.
	 * 
	 * 
	 * 
	 */
	
	public static void main(String[] args) {
		// declaring and initialization of arrays
		int[] marks = {98,75,92,98,98,95};
		
		// Option 2: Separate declaration and initialization
        // int[] marks;
        // marks = new int[]{98, 75, 92, 98, 98, 95};
		
		// accessing array elements.
		System.out.println(marks[0]);
		System.out.println(marks[1]);
		
		
		//printing array elements using for loop
		for(int i=0;i<marks.length;i++) {
			// .length returns the size of the array
			System.out.print(marks[i]+" ");
		}
	}
}
