package Multithreading;

public class Test {

	
	public static void main(String[] args) {
		Counter counter = new Counter();
		MyThread1 ob1 = new MyThread1(counter);
		MyThread1 ob2 = new MyThread1(counter);
		
		ob1.start();
		ob2.start();
		
		try {
			ob1.join();
			ob2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		System.out.println(counter.getCount());

	}
}
