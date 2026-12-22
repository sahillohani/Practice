import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
public class PersonSort {
	int age;
	String name;
	
	
	
	public int getAge() {
		return age;
	}



	public void setAge(int age) {
		this.age = age;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public PersonSort(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}



	public static void main(String[] args) {
		ArrayList<PersonSort> al = new ArrayList<PersonSort>();
		
		PersonSort ob = new PersonSort(23, "sahil");
		PersonSort ob1 = new PersonSort(12, "raja");

		al.add(ob);
		al.add(ob1);
		
		
		
		List<PersonSort> obs=  al.stream().sorted().sorted(Comparator.comparingInt(PersonSort->PersonSort.getAge())).collect(Collectors.toList());
		
		
	}	

	
	
	
}
