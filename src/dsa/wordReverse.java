package dsa;

public class wordReverse {
public static void main(String[] args) {
	
	String reversedArray=""
			+ "";
	String s = " My name is Lohani";
	
	String[] arr = s.split(" ");

	for(String str : arr) {
		String rev="";
		for(int i = 0;i<str.length();i++) {
			rev = str.charAt(i)+rev;
		}
		reversedArray = reversedArray + " " + rev;
	}
	System.out.println(reversedArray);
}
}
