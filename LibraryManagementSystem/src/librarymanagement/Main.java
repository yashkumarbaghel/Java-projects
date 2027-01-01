package librarymanagement;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scnr = new Scanner(System.in);
		int option;
		String name;
		String bookID;
		String author;
		String category;
		double price;
		boolean isavailable;
		Book book = null;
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
					System.out.println("Name: ");
					name = scnr.nextLine();
					System.out.println("BookID: ");
					bookID = scnr.nextLine();
					System.out.println("Author: ");
					author = scnr.nextLine();
					System.out.println("Category: ");
					category = scnr.nextLine();
					System.out.println("Price: ");
					price = scnr.nextDouble();
					scnr.nextLine();
					System.out.println("IsAvailable(true/false): ");
					isavailable = scnr.nextBoolean();
					System.out.println("Book added.");
					
					book = new Book(name, bookID, author, category, price, isavailable);

				} break;
				case 2:
				{
					if (book != null)
					{
					System.out.println("option 2 selected ");
					System.out.println("Book:  " + book.getName());
					}
					else 
					{
						System.out.println("No book has been added.");
					}
				} break;
				case 3:
				{
					book.displayDetails();
				} break;
				case 4:
				{	
					if ( book != null )
					{
					System.out.println("New name: ");
					String newname = scnr.nextLine();
					book.setName(newname);
					System.out.println("Name Updated.");
					}
					else 
					{
						System.out.println("No book added.");
					}

				} break;
				case 5:
				{
					if (book != null)
					{
					System.out.println("option 5 selected ");
					}
					else 
					{
						System.out.println("No book added.");
					}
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
