package com.futureskillit.polymorphism;

public class TestClassTwo {
	
	/*
	void method(int[] a) {
		
	}
	
	void method(int ... a) { // ... => array; here it is treated as a duplicate method
		
	}
*/
	
	int methodOne(int a, int b) {
		 return a+b;
	}
	
	static int methodOne(int a, double b) {
		 return (int) (a+b);
	}
	
	 double methodOne(double a, int b) {
		 return (a+b);
	}
	

}
