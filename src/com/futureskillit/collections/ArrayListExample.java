package com.futureskillit.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		
	//	ArrayList alistOne = new ArrayList();
		
		ArrayList<Object> alOne = new ArrayList<Object>(); // Object => store any data
		ArrayList<String> alTwo = new ArrayList<String>(); // will allow only String type
		ArrayList<Integer> alThree = new ArrayList<Integer>(); // will allow only integer numbers
		
		
		List<Object> llOne = new ArrayList<Object>();
		List<String> llTwo = new ArrayList<String>();
		
		alOne.add("Test String"); // index =0 
		alOne.add(1000);
		alOne.add(100d);
		alOne.add('A');
		alOne.add(1000);
		alOne.add(null);
		alOne.add(null);
		alOne.add(10.123f); // index =7

		
		System.out.println("Intial data in ArrayList : "+ alOne);
		System.out.println("Intial data in ArrayList : "+ alOne.size()); //gives us length /size of an arrayList
		
		//additional data added using index position
		alOne.add(8, 1234L);
		
		System.out.println("Inserted data post index , ArrayList : "+ alOne);
		System.out.println("updated ArrayList size : "+ alOne.size()); 
		
		// alOne.add(20, 1234L); // java.lang.IndexOutOfBoundsException: Index: 20, Size: 9
		
		alOne.addFirst(true); // adding data in first position 
		alOne.addLast("End of the array list");
		
		System.out.println("Inserted  boolean using addFirst to ArrayList : "+ alOne);
		System.out.println("updated ArrayList size post addFirst & addLast : "+ alOne.size()); 
		
		alOne.add(3, 200d);
		System.out.println("Inserted data to ArrayList : "+ alOne);
		System.out.println("updated ArrayList size post addFirst & addLast : "+ alOne.size()); 

		System.out.println("---------------------------------------------------------");
		alOne.remove(0);
		System.out.println("remove data from ArrayList : "+ alOne);
		System.out.println("updated ArrayList size post remove : "+ alOne.size()); 
		
		System.out.println("-----+++++++++++++++++++++++++++++++++++++++++----");
		
		llOne.addAll(alOne);
		// llTwo.addAll(alOne); This is not possible because we are trying to insert Object data to String type
		System.out.println(" data from ArrayList  llOne: "+ llOne);
		System.out.println("llOne ArrayList size: "+ llOne.size()); 
		
		llOne.remove(1);
	//	llOne.get(0);
		System.out.println("remove data from ArrayList llOne: "+ llOne);
		System.out.println("updated ArrayList llOne size post remove : "+ llOne.size()); 
		
		/*
		// it will clear all the data from ArrayList
		llOne.clear();
		System.out.println("clear data from ArrayList llOne: "+ llOne);
		System.out.println("updated ArrayList llOne size post clear : "+ llOne.size()); 
		*/
		
		/* compare to different arrayList */
		System.out.println(alOne.equals(llOne));
		
		System.out.println("*************************************");
		// Reading the data from ArrayList - first way 
		for(int i=0; i< alOne.size(); i++) {
			System.out.println(alOne.get(i));
		}
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		// Reading the data from ArrayList - second  way (advanced for loop)
		for(Object obj :  llOne) {
			System.out.println(obj);
		}
		
		// Reading the data from ArrayList - third way (Iterator)
		System.out.println("~~~~~~~~~~ Iterator ~~~~~~~~~~");
		
		Iterator<Object> t = alOne.iterator();
		
		while(t.hasNext()) { // hasNext will return true or false based on element availability
			 System.out.println(t.next()); //next() wil return the element from collection 
		}
		
		System.out.println("~~~~~~~~~~ String ArrayList ~~~~~~~~~~");
		
		alTwo.add("One"); //0
		alTwo.add("Two");
		alTwo.add("Three");
		alTwo.add("Six"); //3 
		alTwo.add("Five");
		System.out.println(alTwo);
		// Update values in array List
		alTwo.set(3,"Four");
		System.out.println("Updated values in alTwo: " + alTwo);
		
		System.out.println("~~~~~~~~~~ Integer ArrayList  & sorting ~~~~~~~~~~");
		
		alThree.add(2000);
		alThree.add(500);
		alThree.add(5000);
		alThree.add(10);
		alThree.add(100);
		System.out.println("values in alThree: " + alThree);
		
		Collections.sort(alThree);
		System.out.println("values in alThree post collections.sort() : " + alThree);
		
		Collections.sort(alTwo);
		System.out.println("values in alTwo post collections.sort() : " + alTwo); // sorting string data
		
		ArrayList<Object> al = (ArrayList<Object>) alTwo.clone();
		System.out.println("Cloned copy : " + al);
		
		//Converting ArrayList to Synchronized
		ArrayList<String> alExample = new ArrayList<String>();
		Collections.synchronizedList(alExample);
	
		
	}

}


// Will store Heterogeneous data type - objects,  derived data types, Objects from wrapper classes <Integer, Double, Boolean etc.,>
// ArrayList are dynamic in size
// ArrayList has a default capacity (10)
// Duplicates can be stores (10, 100 times)
// Multiple null values can be added
// We store the data in index format
// Different methods available to insert(), remove() ; update 
// New Data can be added at Last position
// To read the data from Arraylist we use for loop; advance for-loop ; iterator
// java.util package
//ArrayList is non-synchronized



