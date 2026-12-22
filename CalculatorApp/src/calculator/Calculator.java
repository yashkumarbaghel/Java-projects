package calculator;
import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scnr = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int num1 = scnr.nextInt();
		
		System.out.print("Enter Second number: ");
		int num2 = scnr.nextInt();
		
		int sum = num1 + num2;
		
		System.out.print("Sum: " + sum);
		scnr.close();
	}

}
