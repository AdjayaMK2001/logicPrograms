package BasicProgram;
import java.util.Scanner;

public class DividedByZero {

		public static void main(String args[]) {
			Scanner scn=new Scanner(System.in);
			System.out.println("print a: ");
			int a=scn.nextInt();
			
			try {
				System.out.println(a/0);
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
	}


