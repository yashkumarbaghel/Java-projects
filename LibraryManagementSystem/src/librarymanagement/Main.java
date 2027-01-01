package librarymanagement;
import java.util.Scanner;
import java.util.ArrayList;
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
		ArrayList<Book> books = new ArrayList<>();
		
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
					
					while (true)
					{
						System.out.println("Price: ");
						if (scnr.hasNextDouble())
						{
							price = scnr.nextDouble();
							scnr.nextLine();
							break;
						}
						else 
						{
							System.out.println("Invalid input. Price cannot be string.");
							scnr.nextLine();
						}
					}
					
					String input;
					while (true) {
						System.out.println("IsAvailable(true/false): ");
						input = scnr.nextLine().trim();
						
						if (input.equalsIgnoreCase("true"))
						{
							isavailable = true;
							break;
						}
						else if (input.equalsIgnoreCase("false"))
						{
							isavailable = false;
							break;
						}
						else 
						{
							System.out.println("Invalid input. Please type 'true' or 'false'.");
						}
					} 			
											// creates new object
					Book book = new Book(name, bookID, author, category, price, isavailable);
					books.add(book);		// stores new object
					
					System.out.println("Book added.");
				} break;
				
				case 2:
				{
					if (!books.isEmpty())
					{
					for (Book book : books)
					{
						System.out.println("--------------------");
						book.displayDetails();
						System.out.println("--------------------");
					}
					}
					else 
					{
						System.out.println("No book has been added.");
					}
				} break;
				
				case 3:
				{
					if (!books.isEmpty())
					{
						System.out.println("Enter BookID to search.");
						String searchID = scnr.nextLine();
					
						boolean found = false;
					
						for (Book book : books)
						{
							if (book.getBookID().equalsIgnoreCase(searchID))
							{
								book.displayDetails();
								found = true;
								break;
							}
						}
						if (!found)
						{
							System.out.println("Book not found.");
						}
					
					}	
					else 
					{
						System.out.println("No book added.");
					}
				} break;
				
				case 4:
				{	
					if (!books.isEmpty() )
					{
					System.out.println("New name: ");
					String newname = scnr.nextLine();
				//	book.setName(newname);
					System.out.println("Name Updated.");
					}
					else 
					{
						System.out.println("No book added.");
					}

				} break;
				case 5:
				{
					if (books.isEmpty())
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
