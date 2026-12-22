package com.futureskillit.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class HashSetExample {

	public static void main(String[] args) {
		// Set will not allow duplicate value insertions
		// Set will not support index; store the data using Hashing
		// It is a technique to store & retrieve the data
		
		HashSet<Object> setOne = new HashSet<Object>();
		HashSet<String> setTwo = new HashSet<String>();
		
		Set<Object> setThree = new HashSet<Object>();
		
		setOne.add("Test String"); // index =0 
		setOne.add(1000);
		setOne.add(100d);
		setOne.add('A');
		setOne.add(1000);
		setOne.add(null);
		setOne.add(null);
		setOne.add(10.123f); // index =7
		
		
		setTwo.add("Test String");
		setTwo.add("Two");
		setTwo.add("One");
	
		System.out.println("Intial data in setOne : "+ setOne);
		System.out.println("Size of  setOne : "+ setOne.size()); 
		
		setOne.remove(10.123f);
		
		System.out.println("remove data in setOne : "+ setOne);
		System.out.println("Size of  setOne post removal  : "+ setOne.size()); 
		
		/* reading Hashset data */
		
		ArrayList<Object> arraylist = new ArrayList<Object>(setOne);
		System.out.println(arraylist.get(0));
		System.out.println(arraylist.get(1));
		System.out.println(arraylist.get(2));
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		// Reading the data from Hashset - second  way (advanced for loop) ; traditional forloop is not allowed on Hashset because it doesn't store the data in index format
	
		for(Object obj :  setOne) {
			System.out.println(obj);
		}
		
		// Reading the data from Hashset - third way (Iterator)
		System.out.println("~~~~~~~~~~ Iterator ~~~~~~~~~~");
		
		Iterator<Object> t = setOne.iterator();
		
		while(t.hasNext()) { // hasNext will return true or false based on element availability
			 System.out.println(t.next()); //next() will return the element from collection 
		}

		
	}

}
