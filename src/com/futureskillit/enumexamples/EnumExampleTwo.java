package com.futureskillit.enumexamples;

public enum EnumExampleTwo {
	
	ADD, SUBTRACT,MULTIPLY;
	
	double arithmeticOperation(double a, double b) {
		switch(this) {
		case ADD:
			 return a+b;
		case SUBTRACT:
			 return a-b;
		case MULTIPLY:
			 return a*b;
		default :
			throw new AssertionError("error form enum example :" + this); 
		}
	}

}
