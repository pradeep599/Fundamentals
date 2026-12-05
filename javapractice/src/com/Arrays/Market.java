package com.Arrays;

public class Market {

	public static void main(String[] args) {

		int[] arr = { 1, 9, 7, 2, 1, 0 };

		int maxPro = 0;
		int buyDay = 0;
		int sellDay = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				int profit = arr[j] - arr[i];

				if (profit > maxPro) {
					maxPro = profit;
					buyDay = i;
					sellDay = j;
				}
			}
		}

		if (maxPro > 0) {
			System.out.println("Best Buy Day: " + (buyDay + 1));
			System.out.println("Best Buy Price: " + arr[buyDay]);

			System.out.println("Best Sell Day: " + (sellDay + 1));
			System.out.println("Best Sell Price: " + arr[sellDay]);

			System.out.println("Maximum Profit: " + maxPro);
		} else {
            System.out.println("No Profit Possible");
        }
	}

}
