package com.arrays;

public class KthHighest {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 7, 1, 3 };
		int k = 3;
		int max = arr[0];
		for (int i = 0; i < k; i++) {
			max = arr[0];
			for (int j = 0; j < arr.length; j++) {
				if (arr[j] > max) {
					max = arr[j];
				}

			}
			for (int j = 0; j < arr.length; j++) {
				if (arr[j] == max) {
					arr[j] = 0;
					break;
				}
			}

		}
		System.out.println(max);
	}

}
