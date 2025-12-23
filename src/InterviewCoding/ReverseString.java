package InterviewCoding;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String str = sc.next();
		String rev ="";
		
		// Using + concatenation
		
		/*for(int i = str.length()-1;i>=0;i--) {
			rev = rev + str.charAt(i);
		}*/
		
		//Using toCharArrray Method
		
		/*char a[] = str.toCharArray();
		for(int i = str.length()-1;i>=0;i--) {
			rev = rev + a[i];
		}*/
		
		
		System.out.println("Reverse String : "+rev);

	}

}
