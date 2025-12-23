package InterviewCoding;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		
		int num = sc.nextInt();
		//int rev = 0;
		
		//Using algorithm
		
		/* while(num!=0) {
			rev = rev * 10 + (num%10);
			num = num/10;
		} */
		
		//Using StringBuffer
		
		//StringBuffer sb = new StringBuffer(String.valueOf(num));
		//StringBuffer rev = sb.reverse();
		
		
		//Using StringBuilder
		
		StringBuilder sb = new StringBuilder();
		sb.append(num);
		sb.reverse();
		System.out.println("Reverse Number is " + sb);
	}

}
