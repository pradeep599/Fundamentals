package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Anagrams {

	public static void main(String[] args) {

		String[] names = { "eat", "tea", "tan", "ate", "nat", "bat" };

		HashMap<String, ArrayList<String>> map = new HashMap<>();

		for (String name : names) {
			char[] c = name.toCharArray();
			Arrays.sort(c);
			String val = new String(c);

			if (map.containsKey(val)) {
				map.get(val).add(name);
			} else {
				ArrayList<String> list = new ArrayList<>();
				list.add(name);
				map.put(val, list);
			}
		}
		System.out.println(map.values());

	}

}
