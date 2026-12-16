package com.futureskillit.threads;

public class ThreadExampleTwo implements Runnable{

	public static void main(String[] args) {
			
		Thread t1 = new Thread(new ThreadExampleTwo());
		t1.start();
		
		Thread t2 = new Thread(new ThreadExampleTwo());
		t2.start();


	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " working thread =>  from runnabe interface");
		
	}

}
