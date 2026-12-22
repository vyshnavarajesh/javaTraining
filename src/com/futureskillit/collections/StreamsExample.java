package com.futureskillit.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExample {
	
	// Streams allows you process collections of data. It is simple, where you can avoid usage of multiple loops;

	// Filter
	//sort
	//Transform
	//count
	//remove
	//grouping
	
	public static void main(String[] args) {
	
		List<Object> llOne = new ArrayList<Object>();
		
		llOne.add("One"); //0
		llOne.add("Two");
		llOne.add("Three");
		llOne.add("Four"); //3 
		llOne.add("Five");
		llOne.add("One");
		llOne.add("Five");
		
		Stream<Object> streamDistinct =  llOne.stream().distinct(); //read distinct or unique
		//	streamDistinct.forEach(obj -> System.out.println(obj)); // we have avoid for(Object obj : llOne)
		streamDistinct.forEach(System.out::println);
		
		List<Integer> numbers = Arrays.asList(4,10,5,6,20,1,30,40,33,45);
		Stream<Integer> greaterThanFive = numbers.stream() // convert or start point
																					.filter(i -> i > 10); // operation & ending operation
		
		/*
		for(Integer number : numbers ) {
			if(number > 10) {
				System.out.println(number);
			}
		} => converted in to 
			Stream<Integer> greaterThanFive = numbers.stream().filter(i -> i > 10);
		*/
		
		
		greaterThanFive.forEach(System.out::println);
		// System.out.println(greaterThanFive.count());
	
		List<Integer> even = numbers.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println(even);
		
		OptionalInt var = Arrays.stream(new int[] {7,1,5,10,55,2,15}).max();
		System.out.println("max value: " + var);
		
		//Map
		
		List<String> llTwo = new ArrayList<String>();
		
		llTwo.add("Python");
		llTwo.add("GOLANG");
		llTwo.add("JAVA");
		llTwo.add("TYPESCRIPT");
		llTwo.add("C#");
		llTwo.stream().map(String::length).forEach(System.out::println);
		llTwo.stream().sorted().forEach(System.out::println);
		
		

	}

}
