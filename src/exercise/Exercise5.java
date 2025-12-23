package exercise;

import java.util.Scanner;

public class Exercise5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,2,4,6,7,3,10,99};
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] % 2 != 0) {
				System.out.println("odd number is "+arr[i]);
			}
		}
		
	}

}
