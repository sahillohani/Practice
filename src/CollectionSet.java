import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class CollectionSet {
public static void main(String[] args) {
	
	HashSet<Integer> st = new HashSet<Integer>();
	st.add(45);
	st.add(2);
	st.add(989);
	st.add(342);
	
	System.out.println(st);
	
	//intersection --->  only common elements of 2 sets
	
	HashSet<Integer> hst = new HashSet<Integer>();
	hst.add(5);
	hst.add(45);
	hst.add(989);
	hst.add(20);
	
	HashSet<Integer> union = new HashSet<Integer>();
	union.addAll(hst);
	union.addAll(st);
	System.out.println("union of set " + union);
	
	
	System.out.print("using stream");
	Set<Integer> intsec = st.stream().filter(s->hst.contains(s)).collect(Collectors.toSet());
	System.out.println("Intersction of 2 hashtables " + intsec);
	System.out.print("using retailall");
	
	Set<Integer> intsec1 = new HashSet<Integer>();
	intsec1.addAll(st);
	intsec1.retainAll(hst);
	System.out.println("Intersction of 2 hashtables " + intsec1);
	

	
    Set<Integer> intersection = new HashSet<>();
    	for(int s : st) {
    		
    		if(hst.contains(s)) {
    			intersection.add(s);
    		}
    	}
    	System.out.println("usingforeachloop " + intersection);
    	
    	
    	
//    	Set<Integer> difference = st.stream().filter(s->!hst.contains(s)).collect(Collectors.toSet());
	
    	Set<Integer> difference = new HashSet(st);
    	
    	difference.removeAll(hst);
    	System.out.println(difference);
    	
//    	System.out.println(st.
	
    	System.out.println(st);
    		System.out.println("TreeSET ");
//    	TreeSet<Integer>  ts = new TreeSet<>(st);
//    	System.out.println(ts);
    	
	
    	TreeSet<Employee>  ts = new
    			TreeSet<>();

	



	
	
	
	
	
	
}
}
