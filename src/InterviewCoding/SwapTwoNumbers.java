package InterviewCoding;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
		System.out.println("Before Swapping of a and b : "+a+" , "+b);

		//Using third variable
		
		/*int temp = a;  //temp = 10
		 a = b;        //a = 20
		 b = temp;     //b = 10 */
		
		//Without using third variable
		
		a = a+b;  // a =30
		b = a-b;  // b = 30-20=10 
		a = a-b;  // a = 30-10=20 
		
		
		
		System.out.println("After Swapping of a and b : "+a+" , "+b);

	}

}
