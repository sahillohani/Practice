package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeComparisonUsingComparator {
//	static Comparator<Employee> com = new Comparator<Employee>() {
//
//		@Override
//		public int compare(Employee o1, Employee o2) {
//			if(o1.Age>o2.Age) {
//				return -1;				
//			}
//			if(o1.Age<o2.Age){
//				return 1;
//			}
//			else {
//			return 0;
//		}
//		static Comparator<Employee> com1 = (o1,o2)-> (o1.Age > o2.Age) ? -1:(o1.Age < o2.Age) ? 1 : (o1.id > o2.id) ? -1:(o1.id < o2.id) ;

		static Comparator<Employee> com1 = (o1,o2)-> {
			   if (o1.Age > o2.Age) {
			        return -1;
			    } else if (o1.Age < o2.Age) {
			        return 1;
			    } else {
			    	{
			    		if (o1.id > o2.id) {
					        return -1;
					    } else if (o1.id < o2.id) {
					        return 1;}
					      else{
					        return 0;
			    	}
			    	}}
			};
			
				
		

		
	
	 
public static void main(String[] args) {
	
	ArrayList<Employee> al = new ArrayList<>();
	al.add(new Employee(1,23,"Rahul"));
	al.add(new Employee(21,21,"MHMD"));

	al.add(new Employee(5,37,"SARIM"));
	al.add(new Employee(4,21,"Pawan"));
	Collections.sort(al,com1);	
//	al.sort(com1);
	for(Employee obj : al) {
		System.out.println(obj);
	}
	
}
}
//in comparator we implement compare methods 
