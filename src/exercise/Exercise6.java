package exercise;

import java.util.Scanner;

public class Exercise6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1=sc.nextInt();
		System.out.println("Enter num2: ");
		int num2=sc.nextInt();
		if(num1==num2)
		{
			System.out.println("Both num1 and num2 are equal");
		}
		else {
			System.out.println("Both num1 and num2 are not equal");
		}
	}

}
