package com.futureskillit.encapsulation;

import java.util.Arrays;

public class TestEncapsulationDisadvantagesExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulationDisadvantagesExample eb = new EncapsulationDisadvantagesExample();
		
		int[] data = eb.getArrayExample();
		System.out.println("Before updating the array data : " + Arrays.toString(eb.getArrayExample()));

		data[2] = 0;
		System.out.println("After updating the array data : " + Arrays.toString(eb.getArrayExample()));

		System.out.println(" ");
		System.out.println("**************************");
		System.out.println("***** Arrays with Shallow copy ********** ");
		System.out.println("**************************");
		System.out.println(" ");
		
		EncapsulationDisadvantagesExample eb2 = new EncapsulationDisadvantagesExample();
		
		int[] data2 = eb2.getArrayExampleTwo();
		System.out.println("Before updating the array data example 2 : " + Arrays.toString(eb2.getArrayExampleTwo()));

		data2[2] = 0;
		System.out.println("After updating the array data example 2: " + Arrays.toString(eb2.getArrayExampleTwo()));
		
	}

}
