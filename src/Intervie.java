import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

public class Intervie {

//	1. Find duplicate elements in an array
public static void main(String[] args) {
	

	int[] arr = {1,34,2,5,34,65,2,6,84,62,34};
	
	
	for(int i = 0 ;i<arr.length;i++) {
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]==arr[j]) {
				System.out.println(arr[i]);
			}
		}
	}
	
	
	ArrayList<Integer> al = new ArrayList<Integer>();
	HashSet<Integer> hs = new HashSet<Integer>();
	
	for(int x :arr) {
		
		if(!hs.add(x)) {
			al.add(x);
		}
	}
	
//for(int x : arr)
//{
//	System.out.println(x);
//}
//System.out.println(al);

	
//	2. Find first non-repeated character in String

	String s = "abdulbarbie";
	
	
//	3. Reverse a String without using inbuilt methods
String rev = "";
	for(int i = 0; i<s.length();i++) {
		rev =  s.charAt(i)+ rev;
	}
	System.out.println(rev);
	
//	5. Find Top N highest salaries using Streams

	Employee emp = new Employee("Raj", 34, 50000);
	Employee emp1 = new Employee("Raj", 34, 90000);
	Employee emp2 = new Employee("Raj", 34, 35000);

	
	List<Employee> el = new ArrayList<Employee>();
	el.add(emp2);
	el.add(emp1);
	el.add(emp);
	Optional<Employee> ob = el.stream().sorted((e1,e2)->e1.getSalary()>e2.getSalary()?1:-1).findFirst();
 if(ob.isPresent()) {
	 ob.get();
	 
//	 8. Remove duplicates using Streams
//	 9. Find longest substring without repeating characters

 }

}}

