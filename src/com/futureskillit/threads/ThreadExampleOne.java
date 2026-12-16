package com.futureskillit.threads;

public class ThreadExampleOne extends Thread { // Thread - Class
	//Runnable - Interface

	private String t;
	
	ThreadExampleOne(String t){
		this.t = t;
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + " working thread => " + t);
	}
	
	public static void main(String[] args) {
		
		ThreadExampleOne obj = new ThreadExampleOne("Testing threads => ");
		ThreadExampleOne obj2 = new ThreadExampleOne("Testing threads user two => ");
		ThreadExampleOne obj3 = new ThreadExampleOne("Testing threads user Three  => ");
		
		obj.start();
		obj2.start();
		obj3.start();

	}

}
