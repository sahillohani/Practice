import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class CODINGeXRCISES {
public static void main(String[] args) {
	
	
	String s = "my name is sahil";
	String rev = "";
	
	for(int i = 0; i<s.length();i++) {

		System.out.println("loop");
		rev=s.charAt(i)  + rev;
		
	}
	
	System.out.println(rev);
	
	
//	Java program to find duplicate characters in a 
//	string 
	{	

	HashSet<Character> dup = new HashSet<Character>();
	String str ="this is a good boy";
	HashSet<Character> hs = new HashSet<>();
	for(int i=0;i<str.length();i++) {
		char c = str.charAt(i);
		if(!hs.add(c)) {
			dup.add(c);
		}
		
	}
	
	System.out.println(dup);
	
	
	
	HashMap<Character,Integer> dm = new HashMap<Character ,Integer>();
	char[] cc = s.toCharArray();
	
	for(char c : cc) {
		if(dm.containsKey(c)) {
			dm.put(c,dm.get(c)+1);
		}
		else
		{
			dm.put(c,1);
		}
	
	}
	for(Map.Entry<Character,Integer> e : dm.entrySet()) {
		System.out.println(e.getKey()+" : " + e.getValue());
	}
		
	}
		
		int[] array1 = {1, 2, 3, 4, 5}; 
		int[] array2 = {4, 5, 6, 7, 8};
	 
	HashSet<Integer> hc =new HashSet<>();
	
	HashSet<Integer> temp = new HashSet<Integer>();

	for(int i : array1) {
		temp.add(i);
	}
	
	for(int x : array2) {
		if(temp.contains(x)) {
			hc.add(x);
		}
	}
	System.out.println(hc);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}
