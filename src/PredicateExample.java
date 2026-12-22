import java.util.ArrayList;
import java.util.function.Predicate;

public class PredicateExample {

//	static Predicate<Integer> p14= (i) -> i%2 ==0;
		Student obj;
	
    static Predicate<Integer> p = (i) -> {return  i%2 ==0;};

    static Predicate<Integer> p1 = (i) -> i%2 ==0;
    static Predicate<Integer> p2 = (i) -> i%5 ==0;
    static Predicate<Student> findbygender = (Student) -> Student.getGender() == "Male";
//    static 
    static Predicate<Student> getbyrol = (Student) -> Student.getRollno() >= 2;

	
	public static void main(String[] args) {
		
		System.out.println(p1.test(50));
//		System.out.println(p1.	

		System.out.println(p1.and(p2).test(5));
		System.out.println(p1.or(p2).test(16));
		System.out.println(p1.and(p2).negate().test(60));

		Student obj1 = new Student(1,"Sahil", "Male");
		Student obj2 = new Student(2,"Pawan", "Male");
		Student obj3 = new Student(3,"Sayali", "Femarler");

		ArrayList<Student> Studentlist =  new ArrayList<>();
		Studentlist.add(obj1);
		Studentlist.add(obj2);
		Studentlist.add(obj3);
//		System.out.println(Studentlist);
		
		
		Studentlist.forEach(Student -> {
			if (findbygender.test(Student)) 
			{
				System.out.println(Student);
			}});
					System.out.println("cindition changw");
		Studentlist.forEach(Student1 -> {
			if (findbygender.and(getbyrol).test(Student1))
		
				{
					System.out.println(Student1);
				}});
				
		}
			
				
	
		}
		
	
		
