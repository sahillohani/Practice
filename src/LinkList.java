import java.util.LinkedList;

public class LinkList {
public static void main(String[] args) {
	
	
	LinkedList<String> ll = new LinkedList();
	ll.add("SAHIL");
	ll.add("pAWAN");
	ll.add("SAYALI");
	ll.add("MHMD");
	
	
	
	for(String s : ll) {
		System.out.println(s);
	}
	System.out.println("using for each");
	ll.forEach(s->System.out.println(s));
	
	System.out.println("changing elemt");
	ll.set(3,"noor");
	
	System.out.println(ll);
//ll.remove()"noor/
//	ll.remove(3)
	
	Object[] listarray =  ll.toArray();
	System.out.println(listarray);
	
	
	
}
}
