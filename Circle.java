import java.util.Scanner;

public class Circle {
	int radius;
	 
	void calculateArea() {
		double area = 3.14 * radius * radius ;
		
		System.out.println("Radius : "+radius+"\nArea : "+area);
	}

	public static void main(String[] args) {
		Scanner scan  = new Scanner(System.in);
		Circle r = new Circle();
		
		System.out.println("Enter the Radius of the Circle : ");
		r.radius = scan.nextInt();
		
		r.calculateArea();

	}

}
