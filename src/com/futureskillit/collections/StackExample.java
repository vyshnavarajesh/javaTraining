package com.futureskillit.collections;

import java.util.Stack;

public class StackExample {
	
	// It will allow only Homogeneous data type
	// Follows LIFO => Last In First Out
	// Stack is synchronized
	
	public static void main(String[] args) {
		
		Stack<Integer> s = new Stack<>();
		
		s.push(100);
		s.push(200);
		s.push(300);
		s.push(400);
		s.push(500);
		
		System.out.println("Initial data in stack : " + s);
		System.out.println(" data in stack after peek() : " + s.peek());
		System.out.println(" data in stack after peek() : " + s);
		System.out.println("pop() from stack : " + s.pop()); // retrieve the data & remove -500
		System.out.println(" data in stack after pop() : " + s);
		
		System.out.println("pop() from stack : " + s.pop()); // retrieve the data & remove - 400
		System.out.println(" data in stack after pop() : " + s);
		
		
		System.out.println("check if the stack is empty : "+ s.empty());
		
		System.out.print("data in position of stack : " + s.search(400)); // returns index value based on the data
			
		
	}
	

}
