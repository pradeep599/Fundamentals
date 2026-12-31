package com.Collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class DuplicateValue {

	public static void main(String[] args) {

		HashMap<Integer,String> map = new HashMap<>();
		map.put(1, "Java");
		map.put(2, "Python");
		map.put(3, "Java");
		map.put(4, "Python");
		map.put(5, "Data Science");
		map.put(6, "Data Science");
		map.put(7, "Cyber Security");
		map.put(8, "Python");
		
		Set<String> s = new HashSet<>();
		Set<String> dup = new HashSet<>();
		
		for(String value:map.values()) {
			if(!s.add(value)) {
				dup.add(value);
			}
		}
		System.out.println("Duplicate Values:" + dup);
		
	}

}
