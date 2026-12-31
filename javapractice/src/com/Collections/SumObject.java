package com.Collections;

public class SumObject {

	public static void main(String[] args) {

		Object[] obj = { 10, 20, new Object[] { 10, 20, 30 }, new Object[] { 50, 60 } };

		int sum = 0;

		for (Object O : obj) {
			if (O instanceof Integer) {
				sum = sum + (Integer) O;
			} else {
				for (Object X : (Object[]) O) {
					if (X instanceof Object[]) {
						Object[] j = (Object[]) X;
						
						for(int i=0;i<j.length;i++) {
							sum=sum+(Integer)j[i];
						}
					}
				}

			}

		}
		System.out.println("Sum:" + sum);
	}

}
