import java.util.HashMap;
import java.util.Map;

public class FrequencyOfChar {
public static void main(String[] args) {
	
	String obj = "this is a boy";
	
	
	HashMap<Character,Integer> freq = new HashMap<>();
	
	char[] arr = obj.toCharArray();
	
	for(char c : arr) {
		
		if(freq.containsKey(c)) {
			freq.put(c, freq.get(c)+1);			
		}
		else
			freq.put(c,1);
	}
	
	
	for(Map.Entry<Character,Integer> entry : freq.entrySet()){
			
	 System.out.println(entry.getKey() + " " + entry.getValue());
	}
	
	
}
}
