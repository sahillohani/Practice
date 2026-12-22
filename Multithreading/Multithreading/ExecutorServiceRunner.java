package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread{

Task(int number){
	this.number=number;
	
}
	private int number;



	public void run() {
		System.out.println("Task " + number + " started");
		for(int i= number*100 ;i<=number*20+99; i++) {

			System.out.print
			(i + " ");
			}
		
		System.out.println(" "+ Thread.currentThread().getName()+ " Completed");

	}

}
public class ExecutorServiceRunner{
	public static void main(String[] args) {
		Task t1 = new Task(3);
		Task t2 = new Task(4);
		Task t3 = new Task(5);
		Task t4 = new Task(6);

//		t1.start();
//		ExecutorService exService = Executors.newSingleThreadExecutor();
//		exService.execute(t1);
//		exService.execute(t2);
//		exService.execute(t3);
//		exService.execute(t4);

//		System.out.println("_______________________");
		
		ExecutorService fpExService = Executors.newFixedThreadPool(2);

		fpExService.execute(t1);
		fpExService.execute(t2);
		fpExService.execute(t3);
		fpExService.execute(t4);


		
	}
}