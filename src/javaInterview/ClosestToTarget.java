package javaInterview;

public class ClosestToTarget {

	public static void main(String[] args) {
		//Given an array of integers and a target number, find the element in the array whose value is closest to the target.

		//Input: [2, 10, 5, 3, 9], Target = 7  
		//Output: 5   // 5 is closest to 7 with difference 2
		
		int arr[] = {2,10,5,3,9};
		int target = 7;
		int closest = arr[0];
		 int minDiff = Math.abs(arr[0]-target);  //5    3
		 
		 for(int num:arr) {						//2     10   5     3    9
			 int diff= Math.abs(num - target);  //5     3    2     4    2
			 if(diff<minDiff) {					//5<5	3<5  2<3   4<2  2<2
				 minDiff = diff;				//      3	 2 
				 closest = num; 				//      10   5
			 }
		 }
		 
		 System.out.println(closest);

	}

}
