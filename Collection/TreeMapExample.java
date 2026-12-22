package Collection;

import java.util.TreeMap;

public class TreeMapExample {
	public static void main(String[] args) {
		
	
	TreeMap<Integer,Employee1> tm = new TreeMap<>();
	tm.put(1, new Employee1(1,32,"sarim"));
	tm.put(2, new Employee1(1, 20, "sahil"));
	tm.put(3, new Employee1(2, 40, "raja"));
	tm.put(4, new Employee1(3,34, "abbay"));

	
	
	
	System.out.println(tm);
}
}