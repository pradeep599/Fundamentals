package com.Collections;

import java.util.Stack;

public class UndoOperation {

	public static void main(String[] args) {

		Stack<String> names=new Stack<>();
		
		names.add("Java");
		names.add("SQL");
		names.add("HTML");
		
		names.pop();
		System.out.println(names);
	}

}
