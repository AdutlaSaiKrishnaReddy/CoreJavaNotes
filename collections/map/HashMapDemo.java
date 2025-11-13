package com.java.collections.map;

import java.util.HashMap;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// Map 
		
		Map<String,Integer> map = new HashMap<>();
		map.put("Krishna", 31651);
		map.put("Jaswanth", 31650);
		map.put("Naveen", 31656);
		
		
		Set<Map.Entry<String , Integer>> entryView = map.entrySet();
		Iterator<Map.Entry<String, Integer>> itr = entryView.iterator();
		
		while(itr.hasNext()) {
			Map.Entry<String, Integer> entry = itr.next();
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
	}
}
