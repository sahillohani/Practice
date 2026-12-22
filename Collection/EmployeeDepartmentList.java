package Collection;

	import java.util.ArrayList;
import java.util.Arrays;
	import java.util.List;
import java.util.stream.Collectors;

	public class EmployeeDepartmentList  {
	    public static void main(String[] args) {
	        List<List<String>> departmentEmployee = Arrays.asList(
	            Arrays.asList("Alice", "Bob"), // HR Department
	            Arrays.asList("Charlie", "David"), // IT Department
	            Arrays.asList("Eve", "Frank") // Finance Department
	        );

	        System.out.println(departmentEmployee);
	        List<String>  fm =  departmentEmployee.stream().flatMap(List::stream).collect(Collectors.toList());
	        List<String> list = Arrays.asList("Geeks", "GFG", "GeeksforGeeks", "gfg");
	     List<String> al =  list.stream().collect(Collectors.toList());
	     
	    System.out.println(al);
	    
	List<String> al1= fm.stream().filter(s->s.startsWith("B") ||s.startsWith("B")).collect(Collectors.toList());
	System.out.println(al1);
	    }
	}
