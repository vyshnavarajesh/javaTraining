package com.futureskillit.collections;

import java.util.PriorityQueue;

public class PriorityQueueExample {

	public static void main(String[] args) {
		
		// FIFO (first In first Out) => doesnt preserve the insertion order
	
		PriorityQueue p = new PriorityQueue();
		
		p.add(100);
		p.add(200);
		p.add(300);
		p.add(400);
		p.offer(500); // offer will add the data
		
	//	p.add(100); // with duplicate insert; insertion order is broken 
		
		System.out.println("Data in priority Queue : " + p );
		
		System.out.println("return the head element : " + p.peek() );
		
		p.remove(100);
		
		System.out.println("Data in priority Queue after removal : " + p );
		
		p.poll();
		
		System.out.println("remove the head element : " + p.peek() ); // peek will remove the data in head position
		
		System.out.println(p.element()); // return the head element
		

	}

}
