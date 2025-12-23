package exercise;

import java.util.Scanner;

public class TernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		boolean rain = false;
//		String result = rain?"bring Umbrella":"Enjoy the sunlight";
//		System.out.println(result);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 : ");
		int num1 = sc.nextInt();
		System.out.println("Enter num2 : ");
		int num2 = sc.nextInt();
		String result = num1 > num2? "num1 is greater": "num2 is greater";
		System.out.println(result);
	}

}
