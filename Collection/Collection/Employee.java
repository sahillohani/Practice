package Collection;

public class Employee {
	int id;	 
	 int Age;
	 String Name;
	public Employee(int id, int age, String name) {
		super();
		this.id = id;
		Age = age;
		Name = name;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", Age=" + Age + ", Name=" + Name + "]";
	}
	
}
