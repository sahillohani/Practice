package Interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.w3c.dom.Comment;

public class coding1 {
public static void main(String[] args) {
//	Find all even numbers from a list using Streams.
//	Find all odd numbers from a list.
//	Convert a list of strings to uppercase.
//	Convert a list of strings to lowercase.
//	Count the total number of elements in a list.
//	Find the first element in a list.
//	Find any element from a stream.
//	Check whether a list contains a specific value.
//	Remove null values from a list.
//	Remove empty strings from a list.
//	Find all strings starting with a specific character.

	//	Find strings whose length is greater than a given value.
//	Calculate the sum of all numbers in a list.
//	Calculate the average of numbers in a list.
//	Find the maximum number in a list.
//	Find the minimum number in a list.
//	Find the square of each number in a list.
//	Sort a list in ascending order.
//	Sort a list in descending order.
//	Find numbers greater than a specific value.
//	Collections-Based Questions
//	Find duplicate elements in a list.
//	Find unique elements in a list.
//	Count the frequency of each element.
	
	
//	Find the second highest number.
//	Find the third highest number.
//	Find the nth highest number.
//	Find the second lowest number.
//	Find common elements between two lists.
//	Merge two lists using Streams.
//	Convert a list into a Set using Streams.
//	Convert a Set into a List using Streams.
//	Flatten a nested list using flatMap().
//	Remove duplicate elements and sort them.
	List<String> secondnames = Arrays.asList("Rohit","Priya","Rahul");

	List<String> names = Arrays.asList(
	        "Rahul",
	        "Priya",
	        "Amit",
	        "Neha",
	        "Karan",
	        "Pooja",
	        "Vikram",
	        "Anjali",
	        "Rohit",
	        "Priya",
	        "Rahul",
	        "Sahil",
	        "",
	        "Java",
	        "Spring"
	);
	ArrayList<Integer> ai  = new ArrayList<Integer>(Arrays.asList(2,323,13,4,5244,1313,43));
	
	ai.stream().filter(n->n%2==0).forEach(n->System.out.print(" "+ n+ " "));;
	ai.stream().filter(n->n%2!=0).forEach(n->System.out.print(" "+  n+ " "));;
    names.stream().map(str->str.toUpperCase()).forEach(System.out::println);
    long si = names.stream().count();
    System.out.println(si);
    Optional<Integer> ss= ai.stream().findFirst();

    ai.contains("Rahul");
    ai.stream().anyMatch(s->s.equals("Rahul"));
  
    List<String> nulllist = Arrays.asList("A", null, "B");
//    nullist.stream().

//nulllist.stream().filter(o->o.equals(null))
    names.stream().filter(n->n.startsWith("J")).forEach(System.out::println);

    names.stream().filter(s->s.length()>4).forEach(System.out::println);
    ai.stream().mapToInt(Integer::intValue).average().ifPresent(System.out::println);;

//    ai.stream().mapToInt(Integer::intValue).max().ifPresent(System.out::print);

  ai.stream().max((o1, o2) -> o1>o2?1:- 1).ifPresent(System.out::print);;
  
ai.stream().map(n->n*n).forEach(System.out::println
		);

HashSet<Integer> hs = new HashSet<Integer>();
List<Integer> dp = ai.stream().filter(n->!hs.add(n)).collect(Collectors.toList());
System.out.println("duplicates are " + dp);

HashMap<Integer,Integer> hmm = new HashMap<>();
ai.stream().forEach(n->{
		
			if(hmm.containsKey(n)) {
				hmm.put(n, hmm.get(n)+1);
			}
			else
			{
				hmm.put(n, 1);
			}
});

System.out.println(hmm
		);


//List<Integer> sortedList = ai.stream().sorted((Integer o1,Integer o2) -> o1>o2?1:-1).collect(Collectors.toList());
List<Integer> sortedList = ai.stream().sorted(Integer::compareTo).collect(Collectors.toList());


System.out.println(sortedList);

ai.stream().sorted().distinct().skip(1).findFirst().ifPresent(System.out::println
		);
int bc = ai.stream().sorted().distinct().skip(2).findFirst().orElse(null);
System.out.println(bc);


//common names in list 

List<String> commonNames = secondnames.stream().filter(n->names
		.contains(n)).collect(Collectors.toList());
System.out.println(commonNames		);
//
//names.stream().forEach(secondnames::add(n));
//System.out.println(names)
//;
List<String> mergedList = new ArrayList<>();
names.stream().forEach(n->mergedList.add(n));
System.out.println(mergedList);
secondnames.stream().forEach(n->mergedList.add(n));
System.out.println(mergedList);


  List<String> sd = mergedList.stream().distinct().sorted().collect(Collectors.toList());

  
System.out.println(sd);


ai.stream().sorted((o1,o2)->o1<o2?-1:1).distinct().skip(1).findFirst().ifPresent(System.out::println);


ai.stream().sorted().limit(3).forEach(n->System.out.println("top 3 are "  + n));


//Find duplicate elements.
//Map<Integer, List<String>> mn =
//
//names.stream()
//
//.collect(Collectors.groupingBy((String s) -> s.length()));
Map<Integer,List<String>> mmn =names.stream().collect(Collectors.groupingBy((n)->n.length()));
System.out.println(mmn
		);

}
}