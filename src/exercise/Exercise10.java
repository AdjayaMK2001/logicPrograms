package exercise;

import java.util.Scanner;

public class Exercise10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		
//		boolean cricket = false;
//		boolean football = true;
//		if(cricket || football) {
//			System.out.println("Play");
//		}
//		else {
//			System.out.println("Don't play");
//		}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int number = sc.nextInt();
		if(number%3 == 0 && number%5==0) {
			System.out.println("Number is divisble by 3 and 5");
		}
		else {
			System.out.println("Number is not divisble by 3 and 5");
		}
		
		if(number % 2 ==0) {
			System.out.println("Number is even");
		}
		else {
			System.out.println("Number is odd");
		}
	}

}
