package exercise;

import java.util.Scanner;

public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter mark: ");
//		int mark = sc.nextInt();
//		if(mark>=35) {
//			System.out.println("Pass");
//		}
//		else {
//			System.out.println("Fail");
//		}
		
		System.out.println("Enter Income: ");
		int income = sc.nextInt();
		if(income>=7000) {
			System.out.println("Scholarship is available");
		}
		else {
			System.out.println("Not eligible for scholarship");
		}
	}

}
