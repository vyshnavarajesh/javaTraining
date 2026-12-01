package com.futureskillit.polymorphism;

public class TestClass {
	
	static void overloadedMethod(ClassOne A) {
		System.out.println("Class One");
	}
	
	static void overloadedMethod(ClassTwo B) {
		System.out.println("Class Two");
	}

	static void overloadedMethod(Object obj) {
		System.out.println("Class Three");
	}


	public static void main(String[] args) {
		
		ClassThree c1 = new ClassThree();
		overloadedMethod(c1);
	}

}
