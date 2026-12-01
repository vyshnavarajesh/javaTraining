package com.futureskillit.polymorphism;

public class ChromeDriver { // not extends
	
	String browserName = "mobile Chrome";
	
	public String openBrowser(String browserName) { // 
		this.browserName = browserName;
		System.out.println("Calling mobile chrome browser from chrome class : ");
		return browserName;
	}

}
