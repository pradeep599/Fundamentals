package com.ExceptionHandling;

public class IndexOutException {

	public static void main(String[] args) {
		
		
		String str=null;
		try {
			System.out.println(str.length());			
		}catch(NullPointerException ne) {
			System.out.println("Null Pointer Exception");
			System.err.println(ne.getMessage());
		}
		
	}

}
