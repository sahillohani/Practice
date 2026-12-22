package Multithreading;
class xyz extends Thread{
	
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("inside xyz run method");
	}
}
public class Demo implements Runnable {
public static void main(String[] args) {
	Thread t1 = new Thread(()->System.out.println("hello"));
	Demo obj = new Demo();
	Thread t2  = new Thread(obj);
	t2.start();
	t1.start();
	xyz ob = new xyz();
	ob.start();
}

@Override
public void run() {
	// TODO Auto-generated method stub
	System.out.println("inside runable method");
}


}
