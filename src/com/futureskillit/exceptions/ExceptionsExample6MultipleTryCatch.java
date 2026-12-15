package com.futureskillit.exceptions;

public class ExceptionsExample6MultipleTryCatch {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Start of the program");
		
		 Thread.sleep(1000); //  InterruptedException // throws keyword will handle checked exception 
		 
		 System.out.println("End of thread sleep");
		 
			String s = null;
			int num = 100;
			
			try {
				System.out.println(s.length());
			}catch(NullPointerException e)
			{
				e.printStackTrace();
			}
			
			try {
				 int res = num/0;
				}catch(ArithmeticException e)
				{
					System.out.println(e.getLocalizedMessage());
				}
				
			
			System.out.println("End of the program");
			
	}

}
