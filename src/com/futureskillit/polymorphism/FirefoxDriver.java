package com.futureskillit.polymorphism;

public class FirefoxDriver extends BrowserDriver { // child class of BrowserDriver
	
	String browserName = "Firefox";
	
	public String openBrowser(String browserName) { // 
		this.browserName = browserName;
		System.out.println("Calling Headless browser from firefox class : ");
		return browserName;
	}
	
	public static void  openBrowser(String browserName,boolean incognito, int parallelCount, String testName) { // 
		System.out.println("static method from child firefox Driver ");
	}

	public void closeBrowser() {
		System.out.println("Closing firefox Driver");
	}
	
	

}
