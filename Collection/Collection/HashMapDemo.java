package Collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		HashMap<String,String> hm = new HashMap<>();
		hm.put("India", "Delhi");
		hm.put("Pakistan", "Islamabad");
		hm.put("Bangladesh", "dhaka");	
		hm.put("China", "Beijing");	
		
		System.out.println(hm.get("India"));
		
		System.out.println(hm);
		System.out.println(hm.containsKey("China"));
		
		System.out.println(hm.size());
		
		HashMap copy = (HashMap) hm.clone();
		System.out.println("clone is " + copy);
		
		hm.remove("China");
		System.out.println("after removing " + hm);
				
		System.out.println(hm.keySet());
		for(String i : hm.keySet()) {
			
			System.out.println("Key is " + i);
		}
		
		for(String i : hm.values()) {
			
			System.out.println("value is " + i);
		}
		//printing both values and keys
		for(String i : hm.keySet()) {
			
			System.out.println(" values " + hm.get(i) + " and key are " + i );
		}
		
		//iterating over hashset
		
		for(Entry es : hm.entrySet())
	       System.out.println(es.getKey() +" "+ es.getValue());
	
	}
}


////1
//HashMap<T> map = (HashMap<T>) original.clone()
//and
//
////2
//HashMap<T> map = new HashMap<T>();
//map.putAll(original);
//and
//
////3
//HashMap<T> map = new HashMap<T>(original);