package com.java.generics;

import java.util.HashMap;
import java.util.Map;

public class CustomMap<K, V> {
	
	Map<K, V> map = new HashMap<>();
	
	public void put(K key, V value) {
		map.put(key, value);
	}
	
	public V get(K key) {
		return map.get(key);
	}

	public static void main(String[] args) {
	
		CustomMap<Integer, String> custom_map = new CustomMap<>();
		custom_map.put(1, "Krishna");
		custom_map.put(2, "Charan");
		custom_map.put(1, "Naveen");
		
		System.out.println(custom_map.get(1));
		System.out.println(custom_map.get(2));
	}
}
