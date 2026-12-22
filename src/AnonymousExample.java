interface Eat{
	
	void typeoffood();
	
	
}
class Person{
	
	void display() {
		System.out.println("person class display");
	}
}
public class AnonymousExample {

	public static void main(String[] args) {
		Eat p = new Eat() {                                 //anonymous class
		public void typeoffood(){
			System.out.println("non veg");
		}
		};
		p.typeoffood();
		
		
		
		Person pp = new Person() {
			void display() {
				System.out.println("inside person anonymous display");
			}
		};
		pp.display();
	}
}
