package Multithreading;

class cooking extends Thread{
	public void run() {
		System.out.println("thread print");
	}
}

public class RestaurantThreading {
 public static void main(String[] args) {
	Thread t1 = new cooking();
	Thread t2 = new cooking();
	cooking t3 =new cooking();
	t1.start();
	t2.start();
t3.start();

}
}
