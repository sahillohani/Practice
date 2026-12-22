
public class reverse {
	public static void main(String[] args) {
		
	
String s = "this is a good decision";
//String rev ="";


String[] words = s.split(" ");
String reversedWord = "";
String ReversedString = "";
for(String w: words) {
	 reversedWord = "";

	for(int i = 0; i<w.length(); i++) {
		 reversedWord = w.charAt(i) + reversedWord  ;
	}
	 
	ReversedString = ReversedString + " " +  reversedWord;
	
}
	System.out.println(ReversedString.trim());
	}
}