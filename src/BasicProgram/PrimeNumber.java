package BasicProgram;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		 int num = 5;
//	        boolean isPrime = true;
//	        
//	        if (num < 2) {
//	        	isPrime = false;
//	        }
//	        else {
//	        	
//	        for (int i = 2; i < num; i++) {
//	            if (num % i == 0) {
//	                isPrime = false;
//	                break;
//	            }
//	        }
//	        }
//	        System.out.println(num + " is prime? " + isPrime);
//	    	}
		
		int num = 5;
        long fact = 1;
        
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        
        System.out.println("Factorial of " + num + " is: " + fact);
    }


}
