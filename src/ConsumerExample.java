import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerExample {
	

	static Consumer<Student> cs = (Student ) ->  { System.out.println("the string is " + Student.getName().toUpperCase());};
	static Consumer<Student> cs1 = (Student ) ->  { System.out.println("the string is " + Student.getName().toLowerCase());};

	static Consumer<Student> c2 = Student -> System.out.println("NAme of student is " + Student.getName()+ " Gender is " + Student.getGender());
	
	public static void main(String[] args) {
	
	Student obj1 = new Student(1,"Sahil", "Male");
	Student obj2 = new Student(2,"Pawan", "Male");
	Student obj3 = new Student(1,"Sayali", "Female");

	ArrayList<Student> Studentlist =  new ArrayList<>();
	Studentlist.add(obj1);
	Studentlist.add(obj2);
	Studentlist.add(obj3);
	System.out.println(Studentlist);
	
	
//	ArrayList<Student> ob = new ArrayList();
	
//	cs.accept("HEllo");
//			System.out.println(getnames);
	Consumer<Student> Printname = Student -> System.out.println("Name of a student is  = "+Student.getName());
	
	 Studentlist.forEach(Printname);
	 Studentlist.forEach(Student-> System.out.println(Student.getName()));// same thing instead of using consumer we can directly use lambda exp.
	 Studentlist.forEach(c2);
	 
	 Studentlist.forEach(cs.andThen(cs1));   //Consumer Chanining

     BiConsumer<Integer, Integer> multiply = (a , b )->System.out.println("Multiplication is " + a*b);	
     BiConsumer<Integer, Integer> division = (a , b )->System.out.println("Division is " + a/b);	
     multiply.andThen(division).accept(5, 5);

}
}