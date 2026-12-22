import java.util.*;
import java.util.ArrayList;
public class Student {

	int Rollno;
	String Name;
	String Gender;
	public int getRollno() {
		return Rollno;
	}
	public void setRollno(int rollno) {
		Rollno = rollno;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		Gender = gender;
	}
	public Student(int rollno, String name, String gender) {
		super();
		Rollno = rollno;
		Name = name;
		Gender = gender;
	}
//	@Override
//	public String toString() {
//		return "Student [Rollno=" + Rollno + ", Name=" + Name + ", Gender=" + Gender + ", getRollno()=" + getRollno()
//				+ ", getName()=" + getName() + ", getGender()=" + getGender() + "]";
//	}
	@Override
	public String toString() {
		return "Student [Rollno=" + Rollno + ", Name=" + Name + ", Gender=" + Gender + "]";
	}
//	List<Student> list1 = new ArrayList<>();
	
//	ArrayList StudentList = new ArrayList();
	ArrayList<Student> studentList = new ArrayList<>();
	
}
