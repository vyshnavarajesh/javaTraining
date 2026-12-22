package com.futureskillit.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class VectorExample {
	
	public static void main(String[] args) {
		Vector<Object> vec = new Vector<Object>(); 
		//Vector is synchronized 
		
		vec.add("Test String"); // index =0 
		vec.add(1000);
		vec.add(100d);
		vec.add('A');
		vec.add(1000);
		vec.add(null);
		vec.add(null);
		vec.add(10.123f); // index =7
		
		System.out.println(vec);
		System.out.println(vec.capacity());
		
		//Reset vector size from 10 to 4
		vec.setSize(4);
		System.out.println(vec);
		
		
		// we can use both elements & iterator to read the data
		Enumeration<Object> en = vec.elements();
	
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
		
		

	}

}
