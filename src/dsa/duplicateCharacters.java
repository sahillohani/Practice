package dsa;

import java.util.HashMap;
import java.util.Map;

public class duplicateCharacters {
public static void main(String[] args) {
	
	String str = " How are you?";
	
	char[] ch = str.toCharArray();
	
	Map<Character,Integer> dc = new HashMap<Character, Integer>();
	 for(Character c : ch) {
		 
//		 dc.put(c, (dc.ge))
		 if(dc.containsKey(c)) {
			 dc.put(c, dc.get(c)+1);}
			 else		
				 dc.put(c, 1);
		 
			 
		 }
	 System.out.println(dc);
	 }
	
}

