package com.bank.module;

public class CurrentAccount extends Account {
    
	  public CurrentAccount(String name, int accNo, double balance) {
		  super(name, accNo, balance);
	  }
	  
	  @Override
	  public void withdrw(double amount) {
		   if(balance >= amount) {
			    balance -= amount;
			    transactions[index++] = -amount;
		   } else {
			   System.out.println("Insufficient Balance!");
		   }
	  }
	  @Override
	    public double calculateInterest() {
	        return 0; // no interest
	    }
}
