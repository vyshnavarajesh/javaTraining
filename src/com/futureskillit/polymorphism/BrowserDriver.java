package com.futureskillit.polymorphism;

public class BrowserDriver { // super class or parent class; 
	
	// when inherited  super class methods are modified in sub class or child class; then we call it as method overriding	
	String browserName;
	int parallelCount;
	boolean incognito;
	
	public String openBrowser(String browserName) {
		this.browserName = browserName;
		System.out.println("Calling browser from Main BrowserDriver Class : ");
		return browserName;
	}
	
	public boolean openBrowser(String browserName, boolean incognito) {
		this.incognito = incognito;
		System.out.println("Calling browser-incognito from Main BrowserDriver Class : ");
		return incognito;
	}
	
	public int openBrowser(String browserName, boolean incognito, int parallelCount) {
		this.parallelCount = parallelCount;
		return parallelCount;
	}
	
	public static void openBrowser(String browserName, boolean incognito, int parallelCount, String testName) {
		System.out.println("Static method from BrowserDriver");
	}
	
	
	
	// For overloading
	void sum(int a, long b) { // 2 arguments , int & long type = method name stand same
		System.out.println(a+b);
	}
	
	void sum(long a, int b) { // 10L // this might run in to a ambiguity ; // 2 arguments , long & int type = method name stand same
		System.out.println(a+b);
	}
	
	void sum(int a, int b, int c) {
		System.out.println(a+b+c);
	}
	
	void sum(int a, int b, int c,int d) { // sum(int a, int b, int c,long d) ; // sum(int a, int b, long c,int d) 
		System.out.println(a+b+c+d);
	}
	
	public void sum(int a, int b, int c,long d) { // sum(int a, int b, int c,long d) ; // sum(int a, int b, long c,int d) 
		System.out.println(a+b+c+d);
	}

}



// Polymorphism refers to any entity (operator, methods, constructors) which takes many forms or can be used
// for multiple tasks either during compile or runtime

// Static polymorphism =>  compile time polymorphism => early binding => Method overloading
// Dynamic polymorphism => run time polymorphism => late binding  => Method overriding


// Method overloading => We can have different forms of same method in the same class

// sum(a,b) => a + b
// sum3(a.b,c) => a + b + c // not recommended => sum(a,b,c)
// sum4(a,b,c) => a + b + c +d // not recommended => sum(a,b,c,d)