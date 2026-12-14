package com.futureskillit.enumexamples;

enum Weekdays {SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY}
enum Months {Jan, Feb, Mar,Apr,May}

//enum HttpStatus {200,400, 404, 500, 302, 304}
enum HttpStatusMessage {SUCCESS, NOTFOUND, TIMEOUT, CREATED}

public class EnumExampleOne {

	// public static final 
	public static void main(String[] args) {
		
		String s = "Enum";
		//String s1 = new String();
		Weekdays wd = Weekdays.SATURDAY;

		System.out.println(wd);
		System.out.println("Position of a constant : "+ wd.ordinal());
	
		for(Weekdays w : Weekdays.values()) {
			System.out.println(w);
		}
		
		
	
		
	}	
}
