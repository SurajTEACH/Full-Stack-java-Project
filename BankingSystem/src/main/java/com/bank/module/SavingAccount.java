package com.bank.module;

public class SavingAccount extends Account {
   
	 public SavingAccount(String name, int accNo, double balance) {
		 
		  super(name, accNo, balance);
		  
	 }
	 
	 @Override
	 public void withdraw(double amount) {
		 
		 if(balance - amount >= 1000) {
			 balance -= amount;
			 transactions[index++] = -amount;
		 } else {
			  System.out.println("Minimum balance required");
		 }
	 }
	 
	 @Override
	 public double calculateInterest() {
		  return balance * 0.05;
	 }
}
