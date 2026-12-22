import Multithreading.Test;

public class Test implements interfRight, interfLeft {

	public void m1() {
		System.out.println("method from test");
		interfLeft.super.m1();
	}
//	public static void main(String[] args) {
//		m1();
//	}
	
	public static void main(String[] args) {
		Test obj = new Test();
		obj.m1();
		interfLeft.m2(); // can call by only using inteface name ,,, overriding of these method not possisble
	}
}
