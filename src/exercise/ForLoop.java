package exercise;

import java.util.Scanner;

public class ForLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a: ");
//		int a = sc.nextInt();
//		System.out.println("Enter b: ");
//		int b = sc.nextInt();
//		
//		for(int i= a; i<=b;i++) {
//			System.out.println(i);
//		}
	
//		for (int i = 1;i<=10;i++) {
//			if(i%2==0) {
//				System.out.println("Even number : "+i);
//			}
//		}
//		int oddcount = 0;
//		int evencount = 0;
//		for (int i = 1;i<=15;i++) {
//			if(i%2!=0) {
//				oddcount ++;
//				//System.out.println("Odd number : "+i);
//				
//			}
//			else {
//				evencount++;
//			}
//		}
//		System.out.println("Total odd count: "+oddcount);
//		System.out.println("Total even count: "+evencount);
//	}

		
		for (int i=1;i<=100;i++) {
			if(i % 3 == 0 && i % 5 == 0) {
				System.out.println(i);
			}
		}
	}
}
