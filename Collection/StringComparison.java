package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StringComparison {
//	static Comparator<String> com = new Comparator<String>() {
//
//		@Override
//		public int compare(String o1, String o2) {
//			
//		return o1.compareTo(o2);
//		}
//	};  TO SORT LEXOGRAPHICALLY
	
	static Comparator<String> cmp = new Comparator<String>(){
		
		public int compare(String o1, String o2) {
			if(o1.length()>o2.length()) {
				return -1;
			}
			if(o2.length()<o2.length()) {
				return 1;
			}
			else return 0;
		}
	};
	
        public static void main(String[] args) {
	
	List<String> al = new ArrayList<>();
	al.add("Hello");
	al.add("Are");
	al.add("Abu");	
	al.add("You");
	
	Collections.sort(al);
	
	System.out.println(al);
	
	Collections.sort(al,cmp);
	
	System.out.println(al);


	


	
	
}
}
