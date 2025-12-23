package javaInterview;

import java.util.Arrays;

public class DuplicateElementsSorting {

	public static void main(String[] args) {
		int arr [] = {4, 6, 2, 6, 4, 8, 9, 2};
		
		Arrays.sort(arr);

		// arr[] = { 2,2,4,4,6,6,8,9}
		
		for(int i = 1;i<arr.length;i++) {
			if(arr[i] == arr[i-1]) {
				System.out.println(arr[i]);
			}
		}
	}

}
