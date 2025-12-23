package javaInterview;

public class SecondLargest {

	public static void main(String[] args) {
		int arr[] = {60,78,40,65,10};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MAX_VALUE;
		
		for(int num: arr) {
			
			if(num>largest) {
				secondLargest=largest;
				largest=num;
			}
			else if(num > secondLargest && num != largest) {
				secondLargest = num;
			}
		}
		System.out.println("Second Largest: " + secondLargest);

	}

}

/*
30 30 > -~ true --> sl = -~ , l = 30
78 78 > 30 true --> sl = 30 , l = 78 
56 56 > 78 false--> 56>30 && 56!=78 true --> sl = 56, l = 78
47 47 > 78 false--> 47>56 && 47!=78 false --> sl = 56, l = 78
90 90 > 78 true --> sl = 78 , l = 90
secondLargest = 78
 */