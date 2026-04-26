package com.smart.module;

public class RegularStudent extends Student {
    
	public  RegularStudent(String name, int rollNo, int[] marks) {
		super(name, rollNo, marks);
	}
	
	@Override
	public String getGrade() {
		  double percentage = calculatePercentage();
		  
		  if(percentage >= 80) return "A";
		  else if(percentage >= 60) return "B";
		  else return "C";
	}
}
