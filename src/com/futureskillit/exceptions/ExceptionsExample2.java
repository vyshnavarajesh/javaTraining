package com.futureskillit.exceptions;

public class ExceptionsExample2 extends Object {
	
	void testFour() {
		System.out.println("Start of Test Method Four");
		testThree() ;
		System.out.println("End of Test Method Four");
		}
		
	void testThree() {
		System.out.println("Start of Test Method Three");
		testTwo();
		System.out.println("End of Test Method Three");
		}
	
	void testTwo() {
		System.out.println("Start of Test Method Two");
		testOne();
		System.out.println("End of Test Method Two");
	}
	void testOne() {
		System.out.println("Start of Test Method One");
		
		String s1 = null;
		System.out.println(s1.length());
		
//		String s = "Testing Exception stack";
//		System.out.println(s);
		System.out.println("End of Test Method One");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionsExample2 obj = new ExceptionsExample2();
		obj.testFour();
		

	}

}


// try - catch
// try - catch - finally
//throws 
//throwable
