package com.futureskillit.exceptions;

public class ExceptionsExample4TryCatch {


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
		
		String s1 = "Test";
		int a = 100;
	
		try {
			System.out.println(s1.length());
			int res = a/0;
		}
		catch(NullPointerException e)
		{
			//System.out.println(e.getLocalizedMessage());
			e.printStackTrace();
			System.out.println("Calling from Null pointer exception block");
		}
		catch(ArithmeticException e)
		{
			//System.out.println(e.getLocalizedMessage());
			e.printStackTrace();
			System.out.println("Calling from Arithmetic exception block");
		}
		catch(Exception e)
		{
			//System.out.println(e.getLocalizedMessage());
			e.printStackTrace();
			System.out.println("Calling from Parent exception block");
		}
		finally // DB ; file reading 
		{
			System.out.println("Coming from finally block");
		}
	
		//		String s = "Testing Exception stack";
		//		System.out.println(s);
				
		System.out.println("End of Test Method One");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionsExample4TryCatch obj = new ExceptionsExample4TryCatch();
		obj.testFour();

	}

}

