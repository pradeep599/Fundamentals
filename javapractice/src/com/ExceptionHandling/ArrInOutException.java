package com.ExceptionHandling;

public class ArrInOutException {

	public static void main(String[] args) {
		
		int [] arr =new int[3];

		try {
			arr[0]=10;
			arr[1]=10;
			arr[2]=10;
			arr[3]=10;
			arr[4]=10;
			
		}catch(ArrayIndexOutOfBoundsException arre) {
			System.out.println("Array Index OutOfBounds Exception");
			System.err.println(arre.getMessage());
		}
		System.out.println("Closed");
	}

}
