package javaInterview;

import java.util.*;
public class FindMissingNumbersWithoutSet {

	public static void main(String[] args) {
		 
		int arr [] = {5, 6, 8, 1, 3, 9, 2};
		
		Arrays.sort(arr);
		
		int n = arr[arr.length-1];
		
		int index=0;
		
		for(int i = 1;i<=n;i++) {
			if(index < arr.length && arr[index] == i) {
				index ++;
			}
			else {
				System.out.println(i);
			}
		}


	}

}
/* 
int arr[] = {5, 6, 8, 13, 9, 12};
Arrays.sort(arr);
int start = arr[0];
int end = arr[arr.length-1];
int index =0;
for (int i =start;i<= end;i++){
    if(index < arr.length && arr[index] == i) {
        index++;
    }
    else {
        System.out.println(i);
    }
}
*/