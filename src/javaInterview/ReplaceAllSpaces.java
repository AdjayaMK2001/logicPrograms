package javaInterview;

public class ReplaceAllSpaces {

	public static void main(String[] args) {
		 String str = "java automa tion";
		 String result ="";
		 
		 for(char ch: str.toCharArray()) {
			 if(ch==' ') {
				 result+="20%";
			 }
			 else {
				 result+=ch;
			 }
		 }
		 System.out.println(result);
	}

}
