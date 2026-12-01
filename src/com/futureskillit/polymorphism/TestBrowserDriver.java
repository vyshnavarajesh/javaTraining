package com.futureskillit.polymorphism;

public class TestBrowserDriver {

	public static void main(String[] args) {
		
		BrowserDriver brd = new BrowserDriver();
		System.out.println(brd.openBrowser("Brave"));
		
		FirefoxDriver ff = new FirefoxDriver();
		System.out.println(ff.openBrowser("Firefox"));
		
		ChromeDriver c = new ChromeDriver();
		System.out.println(c.openBrowser("Chrome"));
		
		SafariDriver s = new SafariDriver();
		System.out.println(s.openBrowser("Safari"));
	
		/* Dynamic dispatch */
		System.out.println(" ");
		System.out.println("++++++++++++++++++++++++++++++");
		System.out.println("++++ Dynamic Dispatch +++");
		System.out.println("++++++++++++++++++++++++++++++");
		System.out.println(" ");
		
		BrowserDriver brdOne = new FirefoxDriver(); // reference is of parent; but object is of child class ; up casting
		System.out.println(brdOne.openBrowser("Firefox")); /// here we will still get child class data though we are using parent class reference
	
		BrowserDriver brdTwo = new SafariDriver(); 
		System.out.println(brdTwo.openBrowser("Safari")); 
		
		// BrowserDriver brdThree = new ChromeDriver(); // it is not possible to hold the object of chromedriver under Browserdriver, because it is not a child of browserDriver

	//	FirefoxDriver ffTwo = new BrowserDriver(); //cannot convert from BrowserDriver to FirefoxDriver; we have to cast the
		FirefoxDriver ffThree = (FirefoxDriver) new BrowserDriver(); // Downcasting

	}
	
	
}

/*
Method overloading vs method overriding

Method signature - Method signature should be different in method overloading vs Method signature should be same in method overriding; method name,number of arguments, types of arguments & order of arguments

Return type - Method overloading can have same or different return types vs  Method overriding should have same return types as in parent class or super class

visibility (access modifiers) -  Method overloading can have same or different visibility types vs  Method overriding should have same visibility as in parent class or super class or you can increase the visibility (from private to public). But you cannot decrease the visibility

Static - Method overloading, methods can be static & non-static vs Method overriding - you cannot override static method

Final method - Final methods can be overloaded vs final methods can't be overridden

Class - We just one class for overloading vs we parent vs child classes

private - private methods can be overloaded vs private methods can't be overridden

Binding - early binding (compile time) vs late binding (run time)
*/