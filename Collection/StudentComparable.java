package Collection;

import java.util.ArrayList;
import java.util.Collections;

public class StudentComparable implements Comparable<StudentComparable>{

	int id;	 
	 int Age;
	 String Name;
	public StudentComparable(int id, int age, String name) {
		super();
		this.id = id;
		Age = age;
		Name = name;
	}
	@Override
	public String toString() {
		return "StudentComparison [id=" + id + ", Age=" + Age + ", Name=" + Name + "]";
	}
	@Override
	public int compareTo(StudentComparable o) {
		return  this.Age>o.Age?-1:this.Age<o.Age?1:0; }

	public static void main(String[] args) {
		ArrayList<StudentComparable> al = new ArrayList<>();
		al.add(new StudentComparable(1,23,"Rahul"));
		al.add(new StudentComparable(21,21,"MHMD"));
		al.add(new StudentComparable(5,37,"SARIM"));
		al.add(new StudentComparable(4,29,"Pawan"));
		Collections.sort(al);	
		for(StudentComparable obj : al) {
			System.out.println(obj);
		}
	}


	}
		
	

	
	

