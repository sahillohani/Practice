package Collection;

import java.util.StringTokenizer;

public class TokenizerDemo {
	public static void main(String[] args) {
		 String str = "Hi:THis IS Example:Of:strTOkenizer";
		 StringTokenizer st = new StringTokenizer(str,": ");
		 
		 while(st.hasMoreTokens())
		 {
			 String s = st.nextToken();
			 System.out.println(s);
			 
		 }
	}

}
