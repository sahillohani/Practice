	
public class reverseString {

	public static void main(String[] args) {

		String sr = "this is exam";
		char ch;
		String reversed = "";
		
		for(int i=0;i<sr.length();i++) {
			ch = sr.charAt(i);
			reversed = ch + reversed;
			
		}
		System.out.println(reversed);
	}
	
	
}
