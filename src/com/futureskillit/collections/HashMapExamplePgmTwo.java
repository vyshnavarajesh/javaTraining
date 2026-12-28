package com.futureskillit.collections;

import java.util.HashMap;

public class HashMapExamplePgmTwo {

	public static void main(String[] args) {
	
		String s = "TesT Automation"; // Keys & Values
		
		// String s1 = "Test Automation Programming Language Java Java Script Tye Script Go Language"; 
		
		HashMap<String, Integer> freq = new HashMap<String, Integer>(); 
		
		HashMap<Character, Integer> mapfreq = new HashMap<Character, Integer>(); 
	
		// Inserting each number in to array
		// if element is already present increment by 1
		for(char ct : s.toCharArray()) {
			
			if(mapfreq.containsKey(ct)) // returns -> boolean value  it will check if key is available in the map or not
			{
				 	mapfreq.put(ct, mapfreq.get(ct) +1); // T->2
			}
			else {
					mapfreq.put(ct, 1); // T->1 ; e -> 1 ; s -> 1 ; T -> 
			}
					
		}
		// aaabbcdda => a3b2c1d2a1
		
		System.out.println("Data availabe in the map : " + mapfreq);
		
		for(char ct : mapfreq.keySet()) {
				
			if(mapfreq.get(ct) > 1) {
					System.out.println(ct + " => " + mapfreq.get(ct));
			}
			
		}
			
		
		

	}

}


// Output : a -> 4 ; t -> 2 ; i -> 1