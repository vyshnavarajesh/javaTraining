package com.futureskillit.collections;

import java.util.*;
import java.util.Map.Entry;

public class HashMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// API Headers
		//Key (Authorization) : values (No Auth / BeareToken / username / password)
		// Key Content-ytpe : json or html or xml
		// Internally HashMap uses HashTable
		 
		// But HashTable will not allow null keys & null values
		// HashMap is non-Synchronized ; where as HashTable is synchronized
		// Synchronized is Thread-safe -> only one thread allowed at a time
		
		HashMap<String,String> abc = new HashMap<String,String>();
		
		abc.put("qa","www.stg-google.com");
		abc.put("pre-prod","www.pre-prod-google.com");
		
		abc.put("prod","www.google.com");
		abc.put("prod Two","www.google.com");
		
		abc.put("uat","www.uat-google.com");
		abc.put("uat","www.uat-google.com Two");
		
		// Duplicate null keys can be added, but it reads only latest key
		abc.put(null, "www.nulcom");
		abc.put(null, "www.nulcom Two");
		
		// Duplicate values keys can be added
		abc.put("Null Value example", null);
		abc.put("Null value example Two", null);
		
		System.out.println(abc);
		
		Map<String,String> mapOne = new HashMap<String,String>();
		
		mapOne.put("qa","www.stg-google.com");
		mapOne.put("pre-prod","www.pre-prod-google.com");
		mapOne.put("prod","www.google.com");
		mapOne.put("uat","www.uat-google.com");
		mapOne.put(null, "www.nulcom");
		mapOne.put("Null value example", null);
		
		System.out.println(mapOne.size());
		
		Map<Integer,String> mapTwo = new HashMap<Integer,String>();
		
		mapTwo.put(101,"www.stg-google.com");
		mapTwo.put(102,"www.pre-prod-google.com");
		mapTwo.put(103,"www.google.com");
		mapTwo.put(104,"www.uat-google.com");
		System.out.println(mapTwo.size());
		
		System.out.println(mapTwo);
		
		System.out.println("******************************");
		
		System.out.println(mapTwo.get(101)); // only Keys are allowed 
		System.out.println(mapTwo.get("www.stg-google.com"));
		
		System.out.println("********Get all the keys from Map *******");
		System.out.println(mapTwo.keySet());
		
		System.out.println("********Get all the values from Map *******");
		System.out.println(mapTwo.values());
		
		System.out.println("********validate if  key & values are available in a Map *******");
		System.out.println(mapTwo.containsKey(105));
		System.out.println(mapTwo.containsValue("www.google.com"));
			
		System.out.println("********Get all the keys & values from Map *******");
		System.out.println(mapTwo.entrySet());
		
	/*	for(String obj : abc.keySet()) {
			System.out.println(obj + " => " + abc.get(obj));
		}
		*/
		
		Iterator<Entry<String, String>>  it = mapOne.entrySet().iterator();
		
		while(it.hasNext()) {
			
			Entry<String, String> e = it.next();
			System.out.println(e.getKey() +" ========> " + e.getValue());
		}
		
		
		

	}

}
