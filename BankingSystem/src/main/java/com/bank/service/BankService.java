package com.bank.service;

import com.bank.module.Account;

public class BankService implements Interest {
    
	  private Account account;
	  
	  public BankService(Account account) {
		   this.account = account;
	  }
	  
	  @Override
	  public void addInterest() {
		  double interest = account.calculateInterest();
		  account.deposit(interest);
		  System.out.println("Interest Added"+ interest);
	  }
}
