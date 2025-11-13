package com.java.arrays;

public class TwoDimensionalArrayDemo {

	/* Two-dimensional arrays are basically matrices which have the n rows and m columns in each row.
	 * array declaration syntax:-
	 * 
	 * <datatype>[][] arrayName = new <datatype>[noOfRows][noOfColumns];
	 * 
	 * *** note: if the no of columns in each row is not same then it is called jagged array.
	 * 			 ex:
	 *  			int[][] array = {
	 *  							  {1,2,3,4},
	 *  							  {1,2},
	 *  							  {1},
	 *  							  {1,2,3}
	 *  			}
	 */
	
	public static void main(String[] args) {
		
		// declaring array
		int[][] arr;
		
		// memory allocation + initialization
		arr = new int[][]{{1,2,3},{4,5,6},{7,8,9}};
		
		// declaration + memory allocation + initialization
		int[][] arr1 = new int[][]{{1,2,3},{4,5,6}};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("Another array");
		
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr1[i].length;j++) {
				System.out.print(arr1[i][j]+" "); 
			}
			System.out.println();
		}
	}
}
