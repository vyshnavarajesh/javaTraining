package com.futureskillit.abstraction;

public interface MobileInterface {
	
	String OS = "Android";
	
	default void call() { // default access modifier need to be mentioned explicitly
		videoGames();
		System.out.println("Default method in mobile interface");
	}
	
	static void network() { 
		System.out.println("static method from mobile interface");
	}
	
	void music(); // abstract method or unimplemented method
	
	private void videoGames() { // restricted to only this interface
		System.out.println("private method in mobile interface");
	}
	
	// Selenium Webdriver
	// navigate()
	// click()
	// submit()

}
