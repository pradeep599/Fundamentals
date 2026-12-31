package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ArrayLists {

	public static void main(String[] args) {

		Collection<Integer> c1 = new ArrayList<>();

		c1.add(10);
		c1.add(20);
		c1.add(30);
		c1.add(40);
		c1.add(50);
		c1.add(60);

		Iterator<Integer> i = c1.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());

		}

	}
}
