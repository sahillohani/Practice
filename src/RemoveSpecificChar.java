
public class RemoveSpecificChar {
	
	public static void main(String[] args) {
		
		char ch = 'e';
		String str = " Hello Bebo";
		String cropped = "";
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i) != ch) {
				cropped = cropped + str.charAt(i);
				
			}
			
		}
		System.out.println(cropped);		
		
		int[] arr = {34,2,23,45};
		System.out.println(arr.length);
		
		
		
		
	}

	
	
}
