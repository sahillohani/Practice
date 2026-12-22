
public class nestedClassRunner {

	
	int x ;
	
	class innerclass{
		public void method() {
			x=5;
		}		
	}
	static class staticnestedclass{
	 public void method() {
		 System.out.println("insde nested static class");
	 }
	}
	public static void main(String[] args) {
//		innerclass ob = new innerclass();
		staticnestedclass ob1 = new staticnestedclass();
		ob1.method();
		// we can directly create instance of static nested class , but for inner class we need outerclass object.
		
		nestedClassRunner  nestedclassrunner = new nestedClassRunner();
		innerclass ob = nestedclassrunner.new innerclass();
	}
}
