import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
public class coding1 {

	public static void main(String[] args) {
		
//		List<Integer> newlist = Arrays.asList(34,45,345,12);
		
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(5);
        list.add(545);
        list.add(23);
        list.add(510);
        
         List<Integer> divisiblebytwo =list.stream().filter(num -> num%2==0).collect(Collectors.toList());
         System.out.println(divisiblebytwo);

         Boolean Check =list.stream().allMatch(num -> num%2==0);
         System.out.println(Check);
        
	
}}
