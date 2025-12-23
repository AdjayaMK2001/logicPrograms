package javaInterview;

public class CountVowelsConsonants {

	public static void main(String[] args) {
		 String str = "education";
		 int vowels = 0;
		 int consonants = 0;
		 str = str.toLowerCase();
		 for(char ch : str.toCharArray()) {
			 if(ch >= 'a' && ch <='z') {
				 if("aeiou".indexOf(ch)!= -1) {
					 vowels++;
				 }
				 else {
					 consonants++;
				 }
			 }
		 }
System.out.println("Vowels : "+vowels+ "Consonant: "+consonants);
	}

}
