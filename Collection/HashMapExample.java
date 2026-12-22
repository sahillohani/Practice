package Collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
	public static void main(String[] args) {
		
	
	Map<Integer,String> hm = new HashMap<Integer,String>();
	hm.put(1,"Sahil");
	hm.put(2, "Sarim");
	hm.put(3, "Ruah");
	hm.put(4, "simrah");
	hm.put(5, "sara");

	for(Map.Entry<Integer,String> me : hm.entrySet()) {
		
		
		 System.out.print(me.getKey() + ":");
         System.out.println(me.getValue());
	}

	hm.remove(4);
	
	System.out.println(hm);
	System.out.println("-----------------");

	
	HashMap<Integer,Employee> shm = new HashMap<Integer,Employee>();
	shm.put(1, new Employee(1, 20, "sahil"));
	shm.put(2, new Employee(2, 40, "raja"));
	shm.put(3, new Employee(3,34, "abbay"));


	
	for(Map.Entry<Integer,Employee> mpe : shm.entrySet()) {
//		System.out.println("printingg");
		System.out.println("KEyId of eMployee : " + mpe.getKey() + " values are " + mpe.getValue());
		
	}
	
	}
}
