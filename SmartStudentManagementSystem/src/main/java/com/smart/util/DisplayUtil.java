package com.smart.util;

import com.smart.module.Student;

public class DisplayUtil {
   public static void displayStudent(Student student) {
	   System.out.println("Name: "+ student.getName());
	   System.out.println("Roll No: "+ student.getRollNo());
	   System.out.println("Percentage: "+student.calculatePercentage());
	   System.out.println("Grade: "+ student.getGrade());
   }
}
