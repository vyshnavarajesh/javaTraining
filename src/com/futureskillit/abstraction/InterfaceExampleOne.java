package com.futureskillit.abstraction;

public interface InterfaceExampleOne { // if we make it default, we cannot implement outside the package

		public static final String sb = "Test";
		int a = 10; // we don't need to really specify static final here; by default it will be treated as static final
		
		void test1(); // unimplemented or abstract
		void test2(); // unimplemented or abstract
		
		// private interface methods - java9
		// private static interface methods
		
		/*
		default String defaultMethodInInterface() {
			return "Coming from default method in interface";
		}
		
		static void staticMethodInInterface() {
			System.out.println("Static method from interface");
		}
	*/
}


// Abstraction - It is hiding the implementation & sharing the minimum required functionality
// UPI (NPCI) - it acts an interface for Gpay, Paytm etc., to send money, get bank details & get bank balance of user

//Interfaces & Abstract classes
// UPI (Interface) - addCreditCard ; addDebitCard - no method implementation 
// Implement addCredit Card & addDebitcard implementation
// LoginPage - loginPage(); forgotPassword() ; registration(); guestLoginPage()

// Interfaces is a blueprint of a class; it is a idea/contract; it says what an object can do; without an implementation
// Until Java7 - Interfaces are 100% abstraction
// Later on we have got support for static method; default method & private implementation

// Variables in interfaces are public static final
// interfaces can contain variables & methods (abstract)

// abstract methods contain only method name or method signature
// Interface supports multiple inheritance; but multiple inheritance not allowed for classes
// we use extends key word for inheritance in Interface
// We cannot create constructors for interfaces 
// We cannot create object of an interface
// It is possible to use both implements & extends keyword by child class








