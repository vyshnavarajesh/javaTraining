package com.futureskillit.exceptions;

public class ExceptionsExample7NestedTryCatch {

	void testOne() {
		System.out.println("Start of Test Method One");
		
		String s1 = "Test";
		System.out.println(s1.length());
		
		System.out.println("End of Test Method One");
	}
	
	void testTwo() {
		System.out.println("Start of Test Method Two");
		//testOne();
		int i = 100/0;
		System.out.println("End of Test Method Two");
	}
	
		
	void testThree() {
		try {
				testOne();
				System.out.println("Exception from test One");
				 try {
						testTwo();
						System.out.println("Exception from test Two");
				 }catch(ArithmeticException e) {
					 System.out.println("ArithmeticException block : "+ e.getLocalizedMessage());
				 }			
		}catch(NullPointerException e) {
		/*	
		 // try- catch block is allowed in try ; catch & finally block
			try {	
			}catch(Exception e1) {
			} */

			System.out.println("Null pointer exception block : "+ e.getLocalizedMessage());
		}
	/*	finally {
			try {	
			}catch(Exception e1) {
			} 
		}
		*/
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionsExample7NestedTryCatch obj = new ExceptionsExample7NestedTryCatch();
		obj.testThree();
		

	}

}
