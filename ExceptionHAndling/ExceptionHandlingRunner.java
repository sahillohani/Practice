
public class ExceptionHandlingRunner {
	static void method3(){
		String s1=null;
		System.out.println(s1.length());}
	
	
	static void method2(){
		try{
			
		
		String s=null;
		System.out.println(s.length());}
		catch(Exception ex) {
			System.out.println("exception caught in catch block");
//		ex.printStackTrace();
//		System.exit(1);
		}
		finally{
//			System.exit(1);

			System.out.println("finally printed");
//			System.exit(1);
		}
		System.out.println("method2");
		
	}
	static void method1() {
//		method3();
		method2();
		System.out.println("Method1");

	}
	
	public static void main(String[] args) {
		method1();
		System.out.println("main method");
	}
}
