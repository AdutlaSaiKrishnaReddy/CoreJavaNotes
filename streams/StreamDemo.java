package com.java.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("krishna", "Jaswanth", "Naveen");
		
		List<String> result = names.stream().map(name -> name.toLowerCase()+" ").collect(Collectors.toList());
		
		result.forEach(System.out::print);

	}

}
