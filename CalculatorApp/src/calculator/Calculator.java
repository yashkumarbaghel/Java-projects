package calculator;
import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scnr = new Scanner(System.in);
		int operation;
 do {
		System.out.println("Select operation: ");
		System.out.println("1)Addition ");
		System.out.println("2)Subtraction ");
		System.out.println("3)Multiplication ");
		System.out.println("4)Division ");
		System.out.println("5)Exit ");
		operation = scnr.nextInt();

     if (operation > 0 && operation < 5)
	  {
		System.out.print("Enter first number: ");
		double num1 = scnr.nextDouble();
		
		System.out.print("Enter Second number: ");
		double num2 = scnr.nextDouble();

			switch(operation)
		 {
			case 1: 
			{
				System.out.println("Addition: " + (num1 + num2));
			} break;
			case 2: 
			{
				System.out.println("Subtraction: " + (num1 - num2));
			} break;
			case 3: 
			{
				System.out.println("Multiplication: " + (num1 * num2));
			} break;
			case 4: 
			{
				if (num2 != 0)
				{
					System.out.println("Division: " + num1/num2);
				}
				else
				{
					System.err.println("Invalid Answer. Number cannot be divided by 0. ");
				}

			}
		 }
	  } else if (operation != 5)
	  {
		  System.err.println("Invalid operation.");
	  }
	} while (operation != 5); 
	System.out.print("Application closed. ");

		scnr.close();
	}
	
}
