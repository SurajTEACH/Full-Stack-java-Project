package com.smart.SmartStudentManagementSystem;

import java.util.Scanner;

import com.smart.module.RegularStudent;
import com.smart.module.SportsStudent;
import com.smart.module.Student;
import com.smart.service.GradeService;
import com.smart.util.DisplayUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        
        GradeService service = new GradeService();
        
        System.out.println("Enter number of student");
        
        int n = sc.nextInt();
        
        Student[] students = new Student[n];
        
        for(int i=0; i<n; i++) {
        	 System.out.println("\nEnter details for student " + (i+1));
        	 
        	 sc.nextLine();
        	 
        	 System.out.println("Enter name");
        	 String name = sc.nextLine();
        	 
        	 System.out.println("Enter Roll No");
        	 int roll = sc.nextInt();
        	 
        	 System.out.println("Enter the Number of subject");
        	 int subjects = sc.nextInt();
        	 
        	 int[] marks = new int[subjects];
        	 for(int j=0;j<subjects;j++) {
        		 System.out.println("Enter marks for subject "+ (j+1) + ":");
        		 marks[j] = sc.nextInt();
        	 }
        	 
        	 System.out.println("Enter type (1-Regular, 2-Sports): ");
        	 int type = sc.nextInt();
        	 
        	 if(type == 1) {
        		 students[i] = new RegularStudent(name, roll, marks);
        	 }
        	 else {
        		 students[i] = new SportsStudent(name, roll, marks);
        	 }
        	 
        }
        
     // Display all students
        System.out.println("\n===== STUDENT DETAILS =====");
        
        for (int i = 0; i < students.length; i++) {

            DisplayUtil.displayStudent(students[i]);

            double percentage = students[i].calculatePercentage();

            if (service.isEligible(percentage)) {
                System.out.println("Scholarship: Eligible");
            } else {
                System.out.println("Scholarship: Not Eligible");
            }

            System.out.println("---------------------------");
        }

        sc.close();
        
    }
}
