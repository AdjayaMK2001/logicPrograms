package exercise;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String str = "madam";
//		String reverse = "";
//		//boolean isPalindrome = true;
//		for(int i = str.length()-1;i>=0;i--) {
//			reverse +=str.charAt(i);
//		}
//		if(str.equals(reverse)) {
//			System.out.println(str +" is a Palindrome");
//		}
//		else {
//			System.out.println(str +" is a not Palindrome");
//
//		}
		  String str = "JavaProgramming";
	        String result = "";
	        
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            boolean found = false;
	            
	            for (int j = 0; j < i; j++) {
	                if (str.charAt(j) == ch) {
	                    found = true;
	                    break;
	                }
	            }
	            
	            if (!found) {
	                result += ch;
	            }
	        }

	        System.out.println("String after removing duplicates: " + result);
	    
	}

}
