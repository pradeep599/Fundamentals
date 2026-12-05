package com.ExceptionHandling;

public class UnChException {

	public static void main(String[] args) {

		try {
			System.out.println(10/0);
		}catch(ArithmeticException ae) {
			System.out.println("Arithemetic Exception");
			System.err.println(ae.getMessage());
		}
		System.out.println("Closed ");
	}

}
