package exercise;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("Enter number: ");
//		 a[0] = sc.nextInt();
//		 a[1] = sc.nextInt();
//		 a[2] = sc.nextInt();
//		 a[3] = sc.nextInt();
//		 int total = a[0]+a[1]+a[2]+a[3];
//		 System.out.println("Total is : "+total);
//		
//		System.out.println("Enter number: ");
//		for(int i = 0;i < a.length;i++) {
//			a[i] = sc.nextInt();
//		}
//		for (int j=0;j<a.length;j++) {
//			System.out.println(a[j]);
//		} 
//		
		
//		System.out.println("Print 10 numbers ");
//		for(int i = 1;i<=a.length;i++) {
//			System.out.println(i);
		
		/* Tables */
		
//		System.out.println("Print  table");
//		int num = sc.nextInt();
//		for (int i = 1;i<=a.length;i++) {
//			int mul=i*num;
//			System.out.println(num +" * " +i+ " = " +mul);
//		}
		//Print middle element
//		System.out.println("Enter array size: ");
//		int arraySize = sc.nextInt();
//		int a[]=new int[arraySize];
//		System.out.println("Enter array element: ");
//		for (int i = 0; i<arraySize;i++) {
//			a[i]=sc.nextInt();
//		}
//		 
//		int mid1=a.length/2-1;
//		int mid2=a.length/2;
//		if(a.length % 2==1) {
//		System.out.println(a[mid2]);
//		}
//		else {
//			System.out.println("mid1: " +a[mid1] +" mid2: "+a[mid2]);
//		}
		
		//Print *** 3 times
		
//		for(int i =1;i<=3;i++) {
//			for(int j = 1;j<=3;j++) {
//				System.out.print(" * ");
//			}
//			System.out.println();
//		}
		//print 
		/*  *
		    *  *
		    *  *  *     */
		for(int i = 1;i<=3;i++) {
			for (int j=1;j<=i;j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}
		
	}

}
