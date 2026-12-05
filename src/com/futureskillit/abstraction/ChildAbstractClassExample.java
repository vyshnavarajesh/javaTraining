package com.futureskillit.abstraction;

public abstract class ChildAbstractClassExample extends AbstractClassExample{

	@Override
	void simAccess() {
		System.out.println("Sim Access is implemented in Child abstract class");
	}

	abstract void folderAccess();
	
	// We cannot create object of abstract classes
	/*
	public static void main(String[] args) {
		ChildAbstractClassExample ca = new ChildAbstractClassExample();
		ca.call();
		ca.videoCall();
		ca.simAccess();
	}
	*/
	

	
	
}
