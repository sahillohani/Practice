import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
public class DuplicatElements {
public static void main(String[] args) {
	
	ArrayList<Integer> al = new ArrayList<>(Arrays.asList(23,56,52,12,23));
	
//	ArrayList<Integer> nl = al.stream().filter(num->nl.contains(num))

	List<Integer> nl = al.stream().distinct().collect(Collectors.toList());
//	ArrayList<Integer> nnl = (ArrayList<Integer>) al.stream().distinct().collect(Collectors.toList());
System.out.println(nl
		);
HashSet<Integer> hs = new HashSet<Integer>();
List<Integer> nnl = al.stream().filter(num->hs.add(num)).collect(Collectors.toList());
System.out.println(nnl);
System.out.println(hs);

List<Integer> nn2 = al.stream().distinct().collect(Collectors.toList());

System.out.println(nn2);
}
}
