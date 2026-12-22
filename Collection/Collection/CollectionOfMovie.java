package Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class CollectionOfMovie {

	public static void main(String[] args) {
		ArrayList<Movie> ob = new ArrayList<Movie>();
		ob.add(new Movie(2000,"Veer Zaara",9));
		ob.add(new Movie(2009,"Spiderman",7));
		ob.add(new Movie(2007,"chak de",10));

		Collections.sort(ob);
		System.out.println(ob);
		
		Comparator<Movie> cmp = new Comparator<Movie>() {

			@Override
			public int compare(Movie o1, Movie o2) {
				if(o1.getName().length()>o2.getName().length())
				return 1;
				else 
					return -1;
			}
		};
		Collections.sort(ob,cmp);
		System.out.println(ob);
		
		Comparator<Movie> cmp1 = ((n1,n2)->n1.getName().compareTo(n2.getName()));
		
		Collections.sort(ob,cmp1);
		System.out.println(ob);
	}
}
