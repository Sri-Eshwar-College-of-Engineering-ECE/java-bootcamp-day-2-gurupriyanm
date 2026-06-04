import java.util.Scanner;

public class Employees {
	int basicSalary;
	
	 void calculateSalary() {
		int bonus =5000;
		int total = bonus + basicSalary;
		
		System.out.println("Basic Salary : "+basicSalary+"\nBonus : 5000\nTotal Salary : "+total);
		
		
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Employees emp = new Employees();
		
		System.out.println("Enter the Basic Salary of the EMployee : ");
		emp.basicSalary = scan.nextInt();
		
		emp.calculateSalary();
		

	}

}
