package exercise;

import java.util.Scanner;

public class Exercise12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter tamil mark: ");
//		int tamil = sc.nextInt();
//		System.out.println("Enter english mark: ");
//		int english = sc.nextInt();
//		System.out.println("Enter maths mark: ");
//		int maths = sc.nextInt();
//		System.out.println("Enter science mark: ");
//		int science = sc.nextInt();
//		System.out.println("Enter social mark: ");
//		int social = sc.nextInt();
//		
//		int totalmark = english+social+science+maths+tamil;
//		System.out.println("Total mark: "+totalmark);
//		
//		double average = totalmark/5;
//		 System.out.println("Average is : "+average);
//		if(average < 35) {
//			System.out.println("Additional class is required");
//		}
//		else {
//			System.out.println(" You are good to go");
//		}
		
//		String trafficColor = "rose";
//		if(trafficColor == "red") {
//			System.out.println("stop");
//		}
//		else if(trafficColor=="yellow") {
//			System.out.println("Get ready");
//		}
//		else if(trafficColor=="green") {
//			System.out.println("Go");
//		}else {
//			System.out.println("Color is not available in traffic light");
//		}
		
		System.out.println("Enter Salary: ");
		int salary = sc.nextInt();
		System.out.println("Enter Age: ");
		int age = sc.nextInt();
		if (salary >= 20000 || age <=25) {
			System.out.println("Enter loan amount: ");
			int loanAmount= sc.nextInt();
			if(loanAmount<= 50000) {
				System.out.println("You are eligible for loan");
			}
			else if(loanAmount>50000) {
				System.out.println("Maximum loan amount is 50000");
			}
					
		}
		else {
			System.out.println("No loan");
		}
		
	}

}
