package Multithreading;

public class MyThread extends Thread{
	@Override
	public void run() {
		System.out.println("Thread in run method");
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println(Thread.currentThread().getName());
		MyThread t1 = new MyThread();
		System.out.println(t1.getState());
		
		t1.start();
		System.out.println(t1.getState());	
		
		Thread.sleep(9000);
		System.out.println(Thread.currentThread().getName());
		
		
		System.out.println(t1.getState());

		t1.join();
		
		System.out.println(t1.getState());


		
	}
	

}
