package com.futureskillit.exceptions;

public class ExceptionsExample1 {

// Exception & error  is an event that stops/disrupts the execution of a program
// Two types checked(Compile time) & unchecked exception (Runtime)
	
	public static void main(String[] args) {
		
		//Errors are tagged to JVM (Unchecked)
		//OOM Error (Out of Memory)
		//StackOverflowError
		//VirtualMachineError
		
		//Example : JMeter thread creation
		// -Xmx500m Xms500m - 500 threads 
		// -Xmx2g Xms2g - 2000 threads
		
		//ArithmeticException
		//NullpointerException
		//FileNotFoundException
		//IOException
		//NumberFormatException
		//ArrayIndexOutOfBoundsException:
		
		System.out.println("Start of the program");
		
		// Thread.sleep(1000); //  InterruptedException
		
		/*
		String s = null;
		System.out.println(s.length());
		*/
		
		/*	
			int a = 100;
			int res = a/0;
			System.out.println("Result of div : "+ res);
		*/
		
		int[] b = {10,20,30,40};
		System.out.println(b[5]);
		
		System.out.println("End of the program");

	}

}

// Object
// Throwable (Class)
//Child classes - Error & Exception

//Under Exception we have RuntimeException
