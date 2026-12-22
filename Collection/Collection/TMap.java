package Collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class TMap {
public static void main(String[] args) {
	
//    HashMap<Integer,String> tm=new HashMap<>(Map.of(0,"A",1,"B",2,"C",3,"D"));

	
	TreeMap<Integer,String> tm = new TreeMap<>();
	tm.put(0,"Sahil");
	tm.put(1,"sarim");
	tm.put(32, "arjaa");
		
	System.out.println(tm.get(1) );
	
	System.out.println(tm.firstKey());

	
	Entry<Integer,String> e = tm.ceilingEntry(1);
	System.out.println(e);
	
	
	System.out.println(tm);
	
}
}
