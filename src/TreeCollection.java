import java.util.Comparator;
import java.util.TreeSet;

public class TreeCollection {

	public static void main(String[] args) {
	
	
	
//	Comparator<Employee> cmp = (e1,e2)-> Integer.compare(e1.age,e2.age);
//	TreeSet<Employee> ets = new TreeSet<>(cmp);
	TreeSet<Employee> ets = new TreeSet<>();

//    TreeSet<Employee> employee = new TreeSet<>(nameLengthComparator);
    
    ets.add(new Employee("sahil",12,34));
    ets.add(new Employee("PAwan",32,44));
    ets.add(new Employee("mhmd",18,57));


    for(Employee E:ets) {
    	System.out.println(E);
    }

	
    
//	System.out.println(ets);
	
		
//  add(new Employee("sahil",34,12));
  
	
	
}


}