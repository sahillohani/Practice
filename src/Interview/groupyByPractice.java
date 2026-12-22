package Interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class groupyByPractice {
public static void main(String[] args) {
	List<Employee> employees = new ArrayList<Employee>(Arrays.asList(

		    new Employee(1, "John", "IT", 80000, 28),
		    new Employee(2, "David", "IT", 90000, 32),
		    new Employee(3, "Chris", "IT", 75000, 26),

		    new Employee(4, "Sam", "HR", 60000, 30),
		    new Employee(5, "Mike", "HR", 65000, 35),
		    new Employee(6, "Peter", "HR", 70000, 40),

		    new Employee(7, "Alice", "Finance", 85000, 29),
		    new Employee(8, "Emma", "Finance", 95000, 38),
		    new Employee(9, "Sophia", "Finance", 92000, 42),

		    new Employee(10, "Robert", "Admin", 50000, 45),
		    new Employee(11, "James", "Admin", 55000, 33),

		    new Employee(12, "John", "IT", 82000, 31), // duplicate name
		    new Employee(13, "Mike", "Finance", 97000, 36) // duplicate name
	)	);
	
//	Q1. Group Employees By Department
	
	Map<String, List<Employee>> mp = employees.stream().collect(Collectors.groupingBy(n->n.getDepartment()));
	
//	System.out.println(mp);
//	Q3. Group Employee Names By Length
	
	Map<Integer, List<Employee>> gl = employees.stream().collect(Collectors.groupingBy(names->names.getName().length()));	
	
//	System.out.println(gl);
//	Q4. Count Employees Department Wise

	Map<String, Long> dw = employees.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.counting()));
//System.out.println(dw);

//	Q5. Sum Salary Department Wise
	Map<String, Double> sd = employees.stream()
		    .collect(Collectors.groupingBy(
		        Employee::getDepartment,
		        Collectors.summingDouble(emp->emp.getSalary())
		    ));
//	System.out.println(sd			);


//	Q6. Average Salary Per Department
	Map<String,Double> spd =employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(emp->emp.getSalary())));
//System.out.println(spd		);

//Q7. Get Employee Names Department Wise
Map<String,List<String>> end =employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName,Collectors.toList())));
//System.out.println(end);
//Q9. Find Maximum Salary Per Department
Map<String, Optional<Employee>> msd = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy((e1,e2)->(e1.getSalary()>e2.getSalary()?1:-1))));
System.out.println(msd);

//Q12. Group Employees By Age Range
//20-30
//2
//31-40
//3
//41+


Map<String,Integer> ear = employees.stream().collect(Collectors.groupingBy(emp->{
	int age = emp.getAge();
	
}));


}
}
