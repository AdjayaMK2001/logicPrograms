package javaInterview;

public class StringContainsOnlyDigits {

	public static void main(String[] args) {
		String str ="1234az5";
		boolean isDigit = true;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch <'0'|| ch >'9') {
				isDigit= false;
				break;
			}
			
		}
		System.out.println(isDigit);

	}

}
