import java.util.ArrayList;
import java.util.Collections;

public class arrayListSort {
	
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(23);
		list.add(433);
		list.add(01);
		list.add(345);
		list.add(21);
		
		
		
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);

		Collections.sort(list,Collections.reverseOrder());

//		Collections.sort(list, (I1,I2)->(I1>I2)?-1:(I1<I2)?1:0);
		System.out.println(list);
		
		Collections.sort(list,((n1,n2)->n1>n2?1:-1));
		System.out.println(list);

	}

}
