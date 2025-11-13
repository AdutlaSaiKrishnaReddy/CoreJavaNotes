package com.java.collections.list;

import java.util.ArrayList;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayListDemo {

	static void printList(List<Integer> arr) {
		System.out.println("using for loop: arr1");
		for(int i=0;i<arr.size();i++) {           // size() → returns the no of elements in List
			System.out.print(arr.get(i)+" ");     // get() → returns the value at specified index.
		}
		System.out.println("\n");
	}
	
	public static void main(String[] args) {
		
		ArrayList arr = new ArrayList(); // Non-Generic Type: accepts heterogeneous data.
		arr.add("Krishna");
		arr.add("31651");
		
		
		List<Integer> arr1 = new ArrayList<>();  // builds an empty array list, with default size of 10.
		arr1.add(1);
		arr1.add(2);
		arr1.add(3);
		
		printList(arr1);
		
		arr1.remove(2);   // remove(int index) → removes the element at the specified index.
		
		
		
		ArrayList<Integer> arr2 = new ArrayList<>(arr1); // builds an ArrayList of specified collection.
		arr2.removeAll(arr1);  // removesAll(Collection C) → removes the given collection.
		arr2.add(-1);
		arr2.add(-2);
		arr2.add(-3);
		
		ArrayList<Integer> arr3 = new ArrayList<>();
		arr3.add(100);
		arr3.add(200);
		arr3.add(300);
		
		arr1.add(2,3);           // add(int insert, Object 0) → insert specified element at given index. 
		arr1.addAll(arr2);       // addAll(Collection c) → insert collection at end of the list.
		arr1.addAll(3,arr3);     // addAll(int index, Collection c) → insert collection starting from specified index. 
		arr1.set(3, 0);          // set(int index, Object 0) → set the specified index with given value.
			
		System.out.println("does arr1 contains 1 ?: "+arr1.contains(1));
		System.out.println("does arr1 contains 4 ?: "+arr1.contains(4));  // contains(object O) → return true if ArrayList contains given value else false.
		System.out.println("does arr1 contains arr2 ?: "+arr1.containsAll(arr2)); // contains(Collection c) → return true if ArrayList contains 
		
		System.out.println("Is arr2 is Empty..?: "+arr2.isEmpty());
		
		
		
		Object[] array = arr1.toArray();  // converting list to arrays.
		for(int i=0;i<array.length;i++) {
			System.out.print((Integer)array[i]+" ");
		}
		
		String words[] = {"Java", "Python", "c++"};
		List<String> programming_languages = Arrays.asList(words);
		// converting array to list,it is a fixed size of list it does add or remove the elements.
		// but works for this methods get(), contains(), set().
		
		System.out.println(programming_languages);
		
		// This is the way to create modifiable arraylist.
		List<String> p_languages = new ArrayList<>(Arrays.asList(words));
		p_languages.add("C");
		
		
		// printing list in different approaches.
		
		// for each loop
		System.out.println("\nusing for each loop: arr2");
		for(int nums: arr2) {
			System.out.print(nums+" ");
		}
		System.out.println();
		
		// using iterator
		System.out.println("\nusing iterator: arr1");
		Iterator<Integer> itr = arr1.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println();
		
		//using list iterator
		System.out.println("\nusing iterator → printing in reverse: arr3");
		ListIterator<Integer> litr = arr3.listIterator(arr3.size());
		while(litr.hasPrevious()) {
			System.out.print(litr.previous()+" ");
		}
	}
}
