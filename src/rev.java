
public class rev {

	public static void main(String[] args) {
		
		String str = "i know how to reverse";
		
		String rev = "";
//		char ch ;
		
		for(int i=0; i<str.length();i++)
		{
			char ch =str.charAt(i);
			
			rev = ch + rev ;			
		}
		
		System.out.println(rev);
	}
	
	
}
