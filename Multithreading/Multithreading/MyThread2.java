package Multithreading;

public class MyThread2 extends Thread {
	
	
	
	public MyThread2(Counter counter) {
		
		this.counter = counter;
	}


	private  Counter counter;
	
	
	@Override
	public void run(){
		for(int i = 0;i<=1000;i++) {
			counter.increment();
		}
	}

}
