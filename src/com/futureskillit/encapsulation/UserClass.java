package com.futureskillit.encapsulation;

public class UserClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankClass b = new BankClass();
		
		b.setAccountNumber(1001);
	
		b.setAccountBalance(110000);
		
		b.setUsername("Test User");
		
		System.out.println(b);
		
		System.out.println(b.getAccountBalance());
		System.out.println(b.getAccountNumber());

	}

}
