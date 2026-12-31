package com.Collections;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class CountOfWordHash {

	public static void main(String[] args) {

		HashMap<String,Integer> map = new HashMap<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str= sc.nextLine();
		
		String[] words=str.split("\\s+");
		
		for(String word:words) {
			if(map.containsKey(word)) {
				map.put(word, map.get(word)+1);
			}else {
				map.put(word, 1);
			}
		}
		for(Entry<String,Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		sc.close();
	}

}
