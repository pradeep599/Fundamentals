package com.Sortings;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int [] arr = {3,4,6,2,7,5,3,8,6};
		
		int temp=0;
		for(int i=0;i<arr.length-1;i++) {
			boolean flag=false;
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]<arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					flag=true;
				}
			}
			if(!flag) {
				break;
			}
		}
		System.out.print("Sorted Array :"+Arrays.toString(arr));
	}

}
