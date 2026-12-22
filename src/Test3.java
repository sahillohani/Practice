import java.util.HashMap;
import java.util.Map;

public class Test3 {
public static void main(String[] args) {
	
	int[] arr = {4,23,65,23,1,4,4};
	
	HashMap<Integer,Integer> hm = new HashMap<>();
	
	for(int x : arr) {
		
		if(hm.containsKey(x)) {
			hm.put(x,hm.get(x)+1 );
		}
		
		else
			hm.put(x, 1);
	}
	
	for(Map.Entry<Integer, Integer> entry : hm.entrySet()  ) {
		System.out.println(entry.getKey() + " : " + entry.getValue());
		
	}
	
	
	
}
}
