package com.bank.module;

public abstract class Account {
   
	 private String name;
	 private int accNo;
	 protected double balance;
	 protected double[] transactions = new double[10];
	 
	 protected int index = 0;

	 public Account(String name, int accNo, double balance) {
		super();
		this.name = name;
		this.accNo = accNo;
		this.balance = balance;
	 }
	 
	 public String  getName() {
		 return name;
	 }
	 
	 public int getAccNo() {
		  return accNo;
	 }
	 
	 public double getBalance() {
		 return balance;
	 }
	 
	 public void deposit(double amount) {
		 balance += amount;
		 transactions[index++]= amount;
	 }
	 
	 public abstract void withdraw(double amount);
	 public abstract double calculateInterest();
	 
}
