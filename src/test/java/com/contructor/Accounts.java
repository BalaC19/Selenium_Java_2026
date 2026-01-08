package com.contructor;

public class Accounts {

	private String accountNumber;
	private double balance;

	public Accounts(String accountNumber, double balance) {
		if (accountNumber == null || accountNumber.isEmpty()) {
			System.err.println("Error: Account number cannot be null or empty");
			return;
		}
		if (balance < 0) {
			System.err.println("Error: Balance cannot be negative.");
			return;
		}

		this.accountNumber = accountNumber;
		this.balance = balance;

	}

	public static void main(String[] args) {

		Accounts a1 = new Accounts("123456", 2500.00);
		System.out.println(a1.accountNumber);
		System.out.println(a1.balance);

		Accounts a2 = new Accounts("", 400);
		// System.out.println(a2.accountNumber);
		Accounts a3 = new Accounts("1234", -12);

	}

}
