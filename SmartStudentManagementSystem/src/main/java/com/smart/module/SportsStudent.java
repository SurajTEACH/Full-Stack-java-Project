package com.smart.module;

public class SportsStudent extends Student{
    
	public SportsStudent(String name, int rollNo, int[] marks) {
		  super(name, rollNo, marks);
	}
	
	@Override
	public String getGrade() {
		 double percentage = calculatePercentage();
		 
		 // sport student get bonus
		 
		 percentage += 5;
		 
		 if(percentage >= 80) return "A";
		 else if(percentage >= 60) return "B";
		 else return "C";
	}
}
