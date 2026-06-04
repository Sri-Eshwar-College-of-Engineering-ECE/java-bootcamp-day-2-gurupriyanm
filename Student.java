import java.util.Scanner;

public class Student {
	static String name;
	static int rollno;
	
	static void Display() {
		String college = "ABC Engineering College"; // local variable
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("College: " + college);
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		Student details = new Student();
		
		System.out.println("Enter the Student name : ");
		details.name = scan.nextLine();
		
		System.out.println("Enter the Student Roll Number : ");
		details.rollno = scan.nextInt();
		
		Display();

	}

}
