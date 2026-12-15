package com.futureskillit.exceptions;

public class TestExceptionExample9CustomException {
	
	static void voterMethod(int age) throws ExceptionExample9CustomException {
			if(age<18) {
				throw new ExceptionExample9CustomException("Not eligible to vote");
			}else 
			{
				System.out.println("Eligible for vote");
			}
	}
	
	static void voterMethodTwo() throws ExceptionExample9CustomException {
		try {
			 int a=100/0;
		}catch(ArithmeticException e) 
		{
			throw new ExceptionExample9CustomException("Not a valid operation", e);
		}
}

	public static void main(String[] args) throws ExceptionExample9CustomException {
		TestExceptionExample9CustomException.voterMethod(10);
	}

}
