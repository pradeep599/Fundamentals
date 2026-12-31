package com.Collections;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class CountOfHashMap {

	public static void main(String[] args) {

		HashMap<Character, Integer> hm = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String str = sc.nextLine();

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (hm.containsKey(c)) {
				hm.put(c, hm.get(c) + 1);
			} else {
				hm.put(c, 1);
			}
		}

		for (Entry<Character, Integer> entry : hm.entrySet()) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		sc.close();

	}

}
