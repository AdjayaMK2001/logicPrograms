package javaBasic;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a: ");
		int a = sc.nextInt();
		System.out.println("Enter b: ");
		int b = sc.nextInt();
		System.out.println("a = "+a+", b = "+b);
		int c= a+b;
		System.out.println("Sum of a and b is : "+c);
		
		System.out.println("Enter your name: ");
		String name=sc.nextLine();
		System.out.println(name);
		
	}

}
