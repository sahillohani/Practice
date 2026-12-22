
public class ReverseEachWord {
public static void main(String[] args) {
	

	String str = "Coding Is Love";	
	String[] words = str.split(" ");	
	String ReversedString = " ";
	
	for(String word:words) {
		String reverseWord = " ";

		for(int i=0 ; i<word.length();i++) {
			char ch = word.charAt(i);
			reverseWord = ch+ reverseWord ;
		}
//		System.out.println(reverseWord);
		
		ReversedString =ReversedString + reverseWord;
//		System.out.println(ReversedString);
	}
	 
System.out.println(ReversedString);
	
}
}
