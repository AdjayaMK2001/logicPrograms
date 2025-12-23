package practice;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 5;
		boolean isPrime = true;
		
		if(num<2) {
			isPrime = false;
		}
		else {
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		System.out.println( num +" "+  (isPrime ?  "is a Prime Number": "is not a prime number"));
	}

}
