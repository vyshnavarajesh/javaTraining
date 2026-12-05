package com.futureskillit.abstraction;

public abstract class AbstractClassExample {
	
	// Multiple inheritance is not allowed in Abstract classes
	
	int i = 100; // by default it is not static final
	public static final int j = 500;
	
	protected void call() {
		System.out.println("protected method from Abstract class");
	}
	
	public void videoCall() {
		System.out.println("public method from Abstract class");
	}
	
	void videoPlayer() {
		System.out.println("default method from Abstract class");
	}
	
	private void music() {
		System.out.println("private method from Abstract class");
	}
	
	abstract void simAccess();

}
