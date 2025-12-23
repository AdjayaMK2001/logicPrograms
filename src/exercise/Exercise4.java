package exercise;

import java.util.Scanner;

public class Exercise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name: ");
		String name = sc.nextLine();
		System.out.println("Enter Score: ");
		double score = sc.nextDouble();
		sc.nextLine();
		double c = score/10;
		System.out.println("Enter Department: ");
		String department = sc.nextLine();
		System.out.println("My Name is "+name);
		System.out.println("My Score is "+c);
		System.out.println("My Department is "+department);
		
	}

}
