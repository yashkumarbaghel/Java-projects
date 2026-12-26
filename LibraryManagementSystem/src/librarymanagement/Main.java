package librarymanagement;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scnr = new Scanner(System.in);
		int option;
		System.out.println("Welcome to Library Management System! ");
		do {
			System.out.println("1. Add New Book ");
			System.out.println("2. View All Book ");
			System.out.println("3. Search Book ");
			System.out.println("4. Update Book ");
			System.out.println("5. Delete Book ");
			System.out.println("6. Exit ");
			option = scnr.nextInt();
			scnr.nextLine();
			
			if (option > 0 && option < 6)
			{
				switch(option)
				{
				case 1:
				{
					System.out.println("Book added.");
				} break;
				case 2:
				{
					System.out.println("option 2 selected ");
				} break;
				case 3:
				{
					System.out.println("option 3 selected ");
				} break;
				case 4:
				{
					System.out.println("option 4 selected ");
				} break;
				case 5:
				{
					System.out.println("option 5 selected ");
				}
				}
			}
			else if (option != 6)
				System.out.println("Invalid option. Choose option 1-6.");
			
		} while (option != 6);
		System.out.println("System Closed! ");
		scnr.close();
	}

}
