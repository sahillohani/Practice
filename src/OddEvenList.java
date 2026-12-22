import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;
public class OddEvenList {

public static void main(String[] args) {
	
	ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(23,4,12,8,96,33,47));
	System.out.println(al);
List<Integer> evenList = al.stream().filter(num->num%2==0).collect(Collectors.toList());
System.out.println(evenList);
List<Integer> oddList = al.stream().filter(num->num%2!=0).collect(Collectors.toList());
for(Integer x :oddList) {
	System.out.println(x);
};



//LONGEST STRING 
//List<String> strings = Arrays
//.asList("apple", "banana", "cherry", "date", "grapefruit");
//
//String s = strings.stream().max(String.l);
//}}



//Calculate the average age of a list of Person objects using Java streams:

