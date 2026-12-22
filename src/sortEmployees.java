
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class sortEmployees {
public static void main(String[] args) {
	

	
    ArrayList<Employee> employeeList = new ArrayList<>();
    employeeList.add(new Employee( "Alice",1, 50000));
    employeeList.add(new Employee( "Bob",2, 60000));
    employeeList.add(new Employee( "Charlie",3, 55000));
    
    
//    System.out.pritln(employeeList);
    
    System.out.println("Employee List:");
    for (Employee obj : employeeList) {
        System.out.println(obj);
    }
   
   Comparator<Employee> cmp = (e1,e2)->(e1.salary > e2.salary ?-1:1 );

   employeeList.sort(cmp);
   Collections.sort(employeeList, cmp);
    
    System.out.println("Employee List:");
    for (Employee obj : employeeList) {
        System.out.println(obj);
    }
}
}
