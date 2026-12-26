package studentmanagement;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scnr = new Scanner(System.in);
		int operation;
		Student student1 = null;
 do {
		System.out.println("Select operation: ");
		System.out.println("1)Add student ");
		System.out.println("2)Show student details ");
		System.out.println("3)Exit ");
		operation = scnr.nextInt();
		scnr.nextLine();

     if (operation > 0 && operation < 3)
	  {
    	 if (operation == 1)
    	 {
		System.out.print("Enter name: ");
		String name = scnr.nextLine();
		
		System.out.print("Enter age: ");
		int age = scnr.nextInt();
		scnr.nextLine();
		
		System.out.print("Enter studentID: ");
		String studentID = scnr.nextLine();
		
		System.out.print("Enter course: ");
		String course = scnr.nextLine();
		
		student1 = new Student(name, age, studentID, course);
    	 }
    	 else if (operation == 2)
    	 {
    		 if (student1 != null) 
    		 {
    			 student1.displayDetails();
    		 }
    		 else
    		 {
    			 System.out.println("No student info to display.");
    		 }
		 
	    } else if (operation != 3)
	  {
		  System.err.println("Invalid operation.");
	  }
	}
  }while (operation != 3); 
	System.out.println("Application closed. ");

		scnr.close();
	}
	
}

