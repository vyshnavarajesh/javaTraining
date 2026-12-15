package com.futureskillit.exceptions;

public class ExceptionExample9CustomException extends Exception{
	
	public static final int testNum =10;
	
	ExceptionExample9CustomException(String message){
		super(message);
	}
	
	ExceptionExample9CustomException(String message,Throwable t){
		super(message,t);
	}
	
	ExceptionExample9CustomException(Throwable t){
		super(t);
	}


}
