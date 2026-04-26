package com.smart.module;

public abstract class Student {
    
	private String name;
	private int rollNo;
	private int[] marks;
	
	//constructor
	
	public Student(String name, int rollNo, int[] marks) {
		  this.name = name;
		  this.rollNo = rollNo;
		  this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public int[] getMarks() {
		return marks;
	}

	public void setMarks(int[] marks) {
		this.marks = marks;
	}
	
	// method to calculate percantage 
	
	public double calculatePercentage() {
		 int sum = 0;
		 
		 for(int i = 0; i<marks.length;i++) {
			 sum += marks[i];
		 }
		 
		 return sum / marks.length;
	}
	
	// abstracts method 
	
	public abstract String getGrade();
}

