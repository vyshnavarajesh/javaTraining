package com.futureskillit.abstraction;

public class GCAbstractClassExample extends ChildAbstractClassExample{

	@Override
	void folderAccess() {
		
		System.out.println("Implemented in Grand child class");
		
	}

	public static void main(String[] args) {
		GCAbstractClassExample gc = new GCAbstractClassExample();
		gc.call();
		gc.videoCall();
		gc.simAccess();
	}
}
