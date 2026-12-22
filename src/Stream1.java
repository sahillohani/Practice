import java.util.ArrayList;

public class Stream1 {
//	String[] animals = new String[10];
	public static void main(String[] args) {
		
	
	ArrayList<Integer> al= new ArrayList<Integer>();
	al.add(236);
	al.add(983);
	al.add(43);
	al.add(4324);
//	System.out.println(al);
//	printing elements of arraylist even number using for loop
	ArrayList<Integer> result= new ArrayList<Integer>();

	for(int i = 0; i<al.size(); i++)
	{	
	if((al.get(i)) % 2 == 0) {
		result.add(al.get(i));
	}}
		
	System.out.println(result);
	

}}
