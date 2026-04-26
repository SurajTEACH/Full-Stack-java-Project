package com.smart.service;

public class GradeService implements Scholarship {
     
	 @Override
	 public boolean isEligible(double percentage) {
		  
		 return percentage >= 75;
	 }
}
