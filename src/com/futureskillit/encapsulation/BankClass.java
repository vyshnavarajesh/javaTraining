package com.futureskillit.encapsulation;

public class BankClass {
	
	private int accountNumber;
	private int accountBalance;
	private String username;
	private int creditCardNumber;
	
	private int debitCardNumber;
	
	public int getDebitCardNumber() {
		return debitCardNumber;
	}
	
	public void setDebitCardNumber(int debitCardNumber) {
		this.debitCardNumber = debitCardNumber;
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(int accountBalance) {
		this.accountBalance = accountBalance;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public int getCreditCardNumber() {
		return creditCardNumber;
	}
	public void setCreditCardNumber(int creditCardNumber) {
		this.creditCardNumber = creditCardNumber;
	}
	
	
	@Override
	public String toString() {
		return "BankClass [accountNumber=" + accountNumber + ", accountBalance=" + accountBalance + ", username="
				+ username + ", creditCardNumber=" + creditCardNumber + "]";
	}
	
	
	
	
}
