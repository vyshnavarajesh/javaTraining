package com.futureskillit.collections;

import java.util.HashMap;

public class HashMapExamplePgmOne {

	public static void main(String[] args) {
		
		//Number & its frequency
		//int[] intArray = {4,1,3,7,8,9,1,4,7,2,5,6,1};
		
		int[] intArray = {4,1,1,4,1}; // "41114567"
		
		// 1 -> 3 => k , v
		// 4 -> 2
		// 7 -> 2
		// 9 -> 1
	
		
		HashMap<Integer, Integer> frequency = new HashMap<Integer, Integer>(); 
		
		// Inserting each number in to array
		// if element is already present increment by 1
		for(int i : intArray) {
						frequency.put(i,  frequency.getOrDefault(i, 0) + 1);
		}

		System.out.println(" =================");
			frequency.forEach((key , value) -> System.out.println(key + " => " + value));

	}

}
