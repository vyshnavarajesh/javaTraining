package com.futureskillit.abstraction;

public class IphoneClass extends SamsungClass implements  MobileInterface, MotorolaInterface{

	@Override
	public void folderAccess() { // From motorola interface
		
		System.out.println(" Folder access from Motorola implemented");
	}

	@Override
	public void music() { // From mobile interface
		System.out.println(" Music access from mobile implemented");
	}
	
	public static void main(String[] args) {
		
		System.out.println("**********Using Class reference **************");
		IphoneClass i18 = new IphoneClass();
		
		i18.call();
		i18.TelephotoCamera();
		i18.folderAccess();
		i18.music();
	
		System.out.println("*******************************************");
		System.out.println("**********Using interface reference **************");
		MobileInterface m = new IphoneClass(); // m is a reference of MobileInterface Type
		
		m.call();
		// m.TelephotoCamera();
		// m.folderAccess();
		m.music();
		

	}

	

}
