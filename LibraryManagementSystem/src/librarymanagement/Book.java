package librarymanagement;

public class Book {

	private String name;
	private String bookID;
	private String author;
	private String category;
	private double price;
	private boolean availability;
										
										// constructor
	public Book (String name,String bookID,String author,String category,double price,boolean availability)
	{
		this.name = name;
		this.bookID = bookID;
		this.author = author;
		this.category = category;
		this.price = price;
		this.availability = availability;
	}
	
	
	 									// getter 
	public String getName()
	{
		return name;
	}									// setter
	public void setName(String name)
	{
		if ( name != null && !name.trim().isEmpty()) 
		{
			this.name = name;
		}
		else 
		{
			System.out.print("Name cannot be empty. ");
		}
	}
										// getter 
	public String getBookID()
	{
		return bookID;
	}									// setter
	public void setBookID(String bookID)
	{
		this.bookID = bookID;
	}
										// getter
	public String getAuthor()
	{
		return author;
	}									// setter 
	public void setAuthor(String author)
	{
		this.author = author;
	}
										// getter
	public String getCategory()
	{
		return category;
	}									// setter
	public void setCategory(String category)
	{
		this.category = category;
	}
										// getter
	public double getPrice()
	{
		return price;
	}									// setter
	public void setPrice(double price)
	{
		if ( price >= 0 )
		{
			this.price = price;
		}
		else
		{
			System.out.print("Price cannot be negative. ");
		}
	}
										// getter 
	public boolean isAvailability()
	{
		return availability;
	}									// setter
	public void setAvailability(boolean availability)
	{
		this.availability = availability;
	}
	
										// method
	public void displayDetails()
	{
		System.out.println("Name: " + name);
		System.out.println("BookID: " + bookID);
		System.out.println("Author: " + author);
		System.out.println("Category: " + category);
		System.out.println("Price: " + price);
		System.out.println("Availability: " + availability);
	}
}
