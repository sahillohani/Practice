package Multithreading;

public class Example2 {
	public static void main(String[] args) {
		
		Thread t1 = new Thread(new Runnable() {	
	@Override
	public void run() {
		System.out.println("we are now in "+ Thread.currentThread().getName());
		System.out.println("Current thread priority " + Thread.currentThread().getPriority());
	}
});
//Thread t2 = new Thread(()->{System.out.println("tgtt");});
t1.setName("User Defined thread");
System.out.println("We are in thread " + Thread.currentThread().getName());
//t2.start();
t1.setPriority(Thread.MAX_PRIORITY);
t1.start();
System.out.println("We are in thread " + Thread.currentThread().getName());

	}}