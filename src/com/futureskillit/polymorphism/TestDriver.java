package com.futureskillit.polymorphism;

public class TestDriver { // for method overloading
	

	public static void main(String[] args) {
		BrowserDriver brd = new BrowserDriver();
		
		brd.sum(10L, 20);
		//brd.sum(10, 20);
		//brd.sum(10,20,30,40L);
		
		main("Test");
		main(10);
		
	}
	
	// method signature =>  sum(int, int, int, int)
	// can we overload static method = Yes (Example : main method itself) 
	
	public static void main(String args) {
		System.out.println("Overloaded main One");
	}
	
	public static void main(int args) {
		System.out.println("Overloaded main Two");
	}
	

}
