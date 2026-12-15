package com.futureskillit.exceptions;

public class ExceptionsExample8 {
	
	static void voterMethod(int age) {
			if(age<18) {
				throw new ArithmeticException("Not eligible to vote");
			}else 
			{
				System.out.println("Eligible for vote");
			}
	}
	
	static void voterMethod(int age,String gender) {
		if(gender.equalsIgnoreCase("Male") && age <18) {
			throw new NullPointerException("Not eligible to vote due to Null pointer exception");
		}else 
		{
			System.out.println("Eligible for vote");
		}
}
	
	public static void main(String[] args) {
			System.out.println("Before checking the condition");
			try {
				voterMethod(16);
			}
			catch(Exception e) {
				System.out.println(e.getLocalizedMessage());
			}
			System.out.println("End of prgm");
	}
	

}
