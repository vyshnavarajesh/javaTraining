package com.futureskillit.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExample {
	
	// Streams allows you process collections of data. It is simple, where you can avoid usage of multiple loops;
	// Streams doesnt store the data, they are not data structures, it is only performing operations on data
	
	// Filter
	//match
	//find
	//sort
	//Transform
	//count
	//remove
	//.mapping
	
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
		System.out.println("Even numbers from the list : " + even);
		
		List<Integer> odd = numbers.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
		System.out.println("Odd numbers from the list : " + odd);
		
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
		
		List<Integer> numberList = Arrays.asList(6,2,9,1,7,2,5);
		numberList.stream().sorted().forEach(System.out::print);
		System.out.println("========= reverse order =============");
		numberList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);
		
		Set<String> setExampleOne = Set.of("Hamilton","Max", "Vettel", "Kohli", "Dhoni");
		
		System.out.println("========= set natural sort order =============");
		setExampleOne.stream().sorted().forEach(System.out::println);
		
		System.out.println("========= set reverse sort order =============");
		setExampleOne.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		System.out.println("========= Map natural sort order =============");
		Map<Integer,String> mapExampleOne = new HashMap<Integer,String>();
		
		mapExampleOne.put(123,"Hamilton");
		mapExampleOne.put(321,"Max");
		mapExampleOne.put(231,"Vettel");
		mapExampleOne.put(213,"Kohli");
		mapExampleOne.put(132,"Dhoni");
		
		System.out.println("========= Map natural sort order of keys =============");
		
		mapExampleOne.entrySet()
								.stream().sorted(Map.Entry.comparingByKey())
								.forEach((entry) -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		
		System.out.println("========= Map reverse sort order of keys =============");
		
		mapExampleOne.entrySet()
								.stream().sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
								.forEach((entry) -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		
		System.out.println("========= Map natural sort order of Values =============");
		
		mapExampleOne.entrySet()
								.stream().sorted(Map.Entry.comparingByValue())
								.forEach((entry) -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		
		System.out.println("========= Map reverse sort order of Values =============");
		
		mapExampleOne.entrySet()
								.stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
								.forEach((entry) -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		
		// limit() 
		List<Integer> numberListTwo = Arrays.asList(63,21,9,1,7,2,5,38,55,99);
		System.out.println("========= limit() example  =============");
		numberListTwo.stream().limit(4).forEach(System.out::println);
		
		// skip() 
		List<Integer> numberListThree = Arrays.asList(63,21,9,1,7,2,5,38,55,99);
		System.out.println("========= skip() example  =============");
		numberListThree.stream().skip(4).forEach(System.out::println);
		
		// transform() 
		List<Integer> numberListFour = Arrays.asList(63,21,9,1,7,2,5,38,55,99);
		System.out.println("========= transform() example  =============");
		numberListFour.stream().map(Math::negateExact).forEach(System.out::println);
		
		/*
		Long count = numberListFour.stream().count();
		System.out.println(count);
		*/
		
		List<String> nameListOne = Arrays.asList("Hamilton","Max", "Vettel", "Kohli", "Dhoni");
		System.out.println("========= transform() example  Two =============");
		nameListOne.stream().map(String::toUpperCase).forEach(System.out::println);
		//nameListOne.stream().map(String::toLowerCase).forEach(System.out::println);
		
		
		// anyMatch() ; allMatch() ;
		
		List<String> nameListTwo = Arrays.asList("Hamilton","Max", "Vettel", "Kohli", "Dhoni", "Travis", "Messi", "Nico Paz", "Maradona");
		
		//AllMatch
		System.out.println("========= AllMatch() example  One =============");
		boolean res = nameListTwo.stream().allMatch(abc -> abc.startsWith("M"));
		System.out.println(res);
		
		System.out.println("========= anyMatch() example  Two =============");
		boolean res2 = nameListTwo.stream().anyMatch(abc -> abc.startsWith("M"));
		System.out.println(res2);
		
		System.out.println("========= noneMatch() example  Two =============");
		boolean res3 = nameListTwo.stream().noneMatch(abc -> abc.startsWith("M"));
		System.out.println(res3);
		
		//Grouping - it will group the elements based on the function that we pass
		
		List<String> nameListThree = Arrays.asList("Hamilton","Max", "Vettel", "Virat Kohli", "Dhoni", "Travis", "Messi", "Nico Paz", "Maradona");
		
		// Grouping based on the first letter
		
		Map<Character, List<String>> groupbyFirstChar = nameListThree.stream().collect(Collectors.groupingBy(nameThree -> nameThree.charAt(0)));
		System.out.println(groupbyFirstChar);
		
		//group it based on length of each string
		
		Map<Integer, List<String>> groupbyLength = nameListThree.stream().collect(Collectors.groupingBy(String::length));
		System.out.println(groupbyLength);
		
		
	}

}
