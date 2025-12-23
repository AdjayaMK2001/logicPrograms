package javaInterview;

public class ReverseArrayWithoutSecondArray {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,7};
		int start = 0;
		int end = arr.length-1;
		
		while (start<end) {
			int temp = arr[start];   // 1 2
			arr[start]=arr[end];     // 5
			arr[end] = temp;         // 1
			start++;				 // 1
			end--;					 // 3
		}
		
		for(int n: arr) {
			System.out.println(n+" ");
		}

	}

}
