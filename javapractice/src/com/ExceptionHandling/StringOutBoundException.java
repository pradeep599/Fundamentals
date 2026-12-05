package com.ExceptionHandling;

public class StringOutBoundException {

	public static void main(String[] args) {

		int a=1000;
		int b=2;
		int c=a/b;
		
		String str="Java Is Simple By Srikanth Sir And Vishwanath sir";
		
		try {
			System.out.println(str.charAt(c));
		}catch(StringIndexOutOfBoundsException se) {
			System.out.println("String Index OutOfBounds Exception");
			System.err.println(se.getMessage());
		}
		System.out.println("Closed");
	}

}
