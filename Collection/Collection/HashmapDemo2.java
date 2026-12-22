package Collection;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashmapDemo2 {
	public static void main(String[] args) {
		
	
HashMap<String,String> countries = new HashMap<String,String>();


countries.put("India", "Delhi");
countries.put("Pakistan", "Islamabad");
countries.put("Bangladesh", "dhaka");	
countries.put("China", "Beijing");	

for(Entry<String,String> en : countries.entrySet()) {
	System.out.println("Country name is " + en.getKey() + " city name is " + en.getValue());
	System.out.println(countries.get(en.getKey()));

}


System.out.println(countries.get("India"));

}
}