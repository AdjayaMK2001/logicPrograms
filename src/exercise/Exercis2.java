package exercise;

import java.util.Scanner;

public class Exercis2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name: ");
		String name =sc.nextLine();
		System.out.println("Enter Age: ");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Address: ");
		String address=sc.nextLine();
		System.out.println("My Name is "+name);
		System.out.println("My Age is "+age);
		System.out.println("My Address is "+address);
	}

}
