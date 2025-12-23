package javaInterview;

public class DuplicateBruteForce {

	public static void main(String[] args) {
		int arr[] ={4, 6, 2, 6, 4, 8, 9, 2};
		
		for(int i =0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
					break;
				}
			}
		}

	}

}
