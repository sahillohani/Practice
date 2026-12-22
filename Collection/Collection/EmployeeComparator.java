package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeComparator {
public static void main(String[] args) {
	

	
	Comparator<Employee> com = new Comparator<Employee>() {

		@Override
		public int compare(Employee o1, Employee o2) {
			if(o1.Age>o2.Age) {
				return 1;
			}
			return -1;
		}};
		
	ArrayList<Employee> al = new ArrayList<>();
	
	al.add(new Employee(1,23,"Rahul"));
	al.add(new Employee(21,21,"MHMD"));
	al.add(new Employee(5,37,"SARIM"));
	al.add(new Employee(4,21,"Pawan"));
	
	System.out.println(al);
	
	Collections.sort(al, com);
	System.out.println(al);

}}
