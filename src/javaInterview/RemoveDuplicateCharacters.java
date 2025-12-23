package javaInterview;

public class RemoveDuplicateCharacters {

	public static void main(String[] args) {
		String str = "Programming";
		String result ="";
		
		str = str.toLowerCase();
		
		for(char ch : str.toCharArray()) {
			if(result.indexOf(ch)==-1) {
				result+=ch;
			}
		}
System.out.println(result);
	}

}
