package studentmanagement;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student student1 = new Student("Yash", 24, "26162194", "Computer Science");
		Student student2 = new Student("Alice", 22, "26162198", "Computer Science");
		
		student1.displayDetails();
		student2.displayDetails();
		
		student1.setAge(25);
		student1.setCourse("Software Engineering");
		
		System.out.println(student1.getStudentSummary());
		System.out.println("Age next year: " + student1.getAge());
	}

}
