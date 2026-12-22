
package Multithreading;

public class Example extends Thread {
public void run() {
	System.out.println("Running Thread  is "+
Thread.currentThread().getName());}


public void rand() {
	System.out.println("random merthod");
}
	 public static void main(String[] args) throws InterruptedException {
Thread t1 = new Example();
Thread t2 = new Example();
Thread t3 = new Example();

t1.setName("Thread 1");
t2.setName("Thread 2");

t3.setName("Thread 3");
//t2.join();


t1.start();
t2.start();

t2.join();

t3.start();




//t3.start();

}
}
