package com.ExceptionHandling;

import java.util.Scanner;

public class MulExceptions {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter the array length:");
			int len = sc.nextInt();
			int[] arr = new int[len];
			for (int i = 0; i < arr.length; i++) {
				arr[i] = sc.nextInt();
			}
			System.out.println(arr[arr.length + 1]);

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.toString());

		}
		try {
			System.out.println("Enter Something");
			String str = sc.next();
			int a = Integer.parseInt(str);
			System.out.println(a);
		} catch (NumberFormatException ne) {
			System.out.println(ne.toString());

		}
		try {
			System.out.println("Enter a number:");
			int a = sc.nextInt();
			System.out.println("Enter b number:");
			int b = sc.nextInt();
			int c = a / b;
			System.out.println(c);
		} catch (ArithmeticException ae) {
			System.out.println(ae.toString());
		}
		sc.close();
	}

}
