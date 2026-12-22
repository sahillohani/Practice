import java.util.Comparator;

public class ComparatorLambda {
public static void main(String[] args) {
	
	{Comparator<Integer> comparator = new Comparator<Integer>() {
		
			@Override
			public int compare(Integer o1, Integer o2) {
			// TODO Auto-generated method stub
//			return o1.compareTo(o2);
			
			if(o1>o2)
				return -3;
			else if (o1<o2)
				return  4;
			else 
				return 5;
		}
		
	};
     	System.out.println("comparison of 2 digits  " + comparator.compare(3, 5));
	}
     	
     	
     	Comparator<Integer> compLambda = (Integer a , Integer b) -> a.compareTo(b);
     	
     	System.out.println("comparis is   "+ compLambda.compare(5, 6) );
	
     	
}
}