package com.futureskillit.encapsulation;

public class EncapsulationDisadvantagesExample {
	
	private int arrayExample[] = {10,20,30,40,50};
	
	public int[] getArrayExample() {
		return arrayExample;
	}

	public void setArrayExample(int[] arrayExample) {
		this.arrayExample = arrayExample;
	}

	//solution to the array edit problem
	private int arrayExampleTwo[] = {100,200,300,400,500};

	public int[] getArrayExampleTwo() {
		return arrayExampleTwo.clone(); // it creates a copy of your actual data
	}

	public void setArrayExampleTwo(int[] arrayExampleTwo) {
		this.arrayExampleTwo = arrayExampleTwo;
	}
	
	

}
