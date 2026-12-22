package dsa;

public class VowelConsonantCount {
	
	public static void count(String s) {
		int vovel =0,  consonant = 0;
		s.toLowerCase();
		char[] ss = s.toCharArray();
		
		
		
		for(Character a : ss) {

			   if (!Character.isLetter(a)) {
			                continue; 
			   }
			if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u') {	
				vovel++;
			}
			else
				consonant++;
		}
		System.out.println("vovel= "+ vovel + "consonant =" + consonant);
	}

public static void main(String[] args) {
	String s= "whata      reyou doing";
	  
		count(s);
		
		
		
	}
	
}

