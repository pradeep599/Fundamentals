package com.ExceptionHandling;

import java.util.Scanner;

public class InputMissMatchException {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		try {
		System.out.println("Enter a Number:");
		int a = sc.nextInt();
		}catch(Throwable ie) {
			System.out.println("Input MissMatch Exception");
			System.out.println(ie.getMessage());
		}
		System.out.println("Closed");
		
		
		
	}

}
