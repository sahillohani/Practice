package Multithreading;


class task1 extends Thread{
public void run() {
	System.out.println("task1 run method" );
	for(int i=0;i<=10;i++) 
	{		System.out.println(i +  "  "+ Thread.currentThread().getId());	
		
	};

}}

class task2 implements Runnable{
public void run() {
	System.out.println("task2 run method");
	for(int i=11;i<=20;i++) 
	{		System.out.println(i);	
		
	};}}
public class ThreadImpl {


	public static void main(String[] args) throws InterruptedException {
//		task1 ob = new task1();
//		ob.setPriority(10);
//		ob.start();
//		ob.join();
//		task1 ob3 = new task1();
//		ob3.start();
//		
//		
//		task2 ob2 = new task2();
//
//		Thread t2 = new Thread(ob2);
//		t2.start();
		
		task1 ob = new task1();
//		ob.start();
		
		task2 ob1 = new task2();
		Thread t1 = new Thread(ob1);
		t1.start();
		
		


	}

}
