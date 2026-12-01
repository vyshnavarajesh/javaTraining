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
	}
	
	
}
