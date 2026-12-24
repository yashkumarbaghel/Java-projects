package studentmanagement;

public class Student 
{

	      							// instance variables or fields
	private String name;
	private int age;
	private String studentID;
	private String course;
	
									// constructor
	public Student(String name, int age, String studentID, String course) 
	{
		this.name = name;
		this.age = age;
		this.studentID = studentID;
		this.course = course;
	}
	
									// set name
	public void setName(String name) 
	{
		this.name = name;
	}
									// get name
	public String getName() 
	{
		return name;
	}
	
									// set age
		public void setAge(int age) 
	{
		if (age > 0) 
		{
			this.age = age;
		}
		else 
		{
			System.out.println("Age must be positive. ");
		}
	}
									// get age
	public int getAge() 
	{
		return age;
	}
	
									// set studentID
	public void setStudentID(String studentID)
	{
		this.studentID = studentID;
	}
									// get studentID
	public String getStudentID()
	{
		return studentID;
	}
	
									// set courseID
	public void setCourse(String course)
	{
		this.course = course;
	}
									// get course
	public String getCourse()
	{
		return course;
	}
	
	public void displayDetails()
	{
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("StudentID: " + studentID);
		System.out.println("Course: " + course);
		System.out.println();
	}
	
	public String getStudentSummary() 
	{
	    return name + " is studying " + course + ".";
	}
	
	public int getAgeNextYear() 
	{
	    return age + 1;
	}
}
