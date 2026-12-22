import java.util.HashMap;
import java.util.HashSet;
import java.util.stream.Stream;

public class similwarwordscount {
public static void main(String[] args) {
	String str = "sarim lohani";
	char[] ch = str.toCharArray();
	HashMap<Character,Integer> hm = new HashMap<>();
for(char c : ch) {
	if(hm.containsKey(c)) {
		hm.put(c,(hm.get(c)+1));
	}
	else {
//		hm.put(c, 1);
		hm.put(c,hm.getOrDefault(c,1));
	}
	
}
	System.out.println(hm);
}
}
