package com.java.generics;

import java.util.ArrayList;
import java.util.List;

public class CustomList<E> {
	
	List<E> list = new ArrayList<>();
	
	public void add(E element) {
		list.add(element);
	}
	
	public E get(int index) {
		return list.get(index);
	}

	public static void main(String[] args) {

		CustomList<String> names = new CustomList<>();
		names.add("Krishna");
		names.add("Reddy");
		
		System.out.println(names.get(0));
		System.out.println(names.get(1));
		
	}
}
