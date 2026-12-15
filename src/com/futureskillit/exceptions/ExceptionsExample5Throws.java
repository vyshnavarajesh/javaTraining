package com.futureskillit.exceptions;

public class ExceptionsExample5Throws {

	public static void main(String[] args) throws InterruptedException ,NullPointerException{
		
		System.out.println("Start of the program");
		
		 Thread.sleep(1000); //  InterruptedException // throws keyword will handle checked exception 
		 
		 System.out.println("End of thread sleep");
		 
			String s = null;
			
			try {
			System.out.println(s.length());
			}catch(NullPointerException e)
			{
				e.printStackTrace();
			}
			
			System.out.println("End of the program");
			
	}

}
