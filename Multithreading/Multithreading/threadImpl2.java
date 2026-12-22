package Multithreading;

class tasky implements Runnable{

	@Override
	public void run() {
		System.out.print("Implementing runnable");
		
	}
	
}
class taskx extends Thread{
	public void run() {
		System.out.println("in task 1 ");
	}
}
public class threadImpl2 {
	public static void main(String[] args) {
		
	tasky o = new tasky();
	Thread t = new Thread(o);
	t.start();
		
taskx ob = new taskx();
ob.start();
}}
