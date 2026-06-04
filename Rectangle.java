import java.util.Scanner;

public class Rectangle {
	int length;
	int breadth;
	
	void findArea() {
		int area = length * breadth ;
		System.out.println("The area of the rectangle is : "+area);
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Rectangle rec = new Rectangle();
		
		System.out.println("Enter the Length of the Rectable : ");
		rec.length = scan.nextInt();
		
		System.out.println("Enter the breadth of the rectangle : ");
		rec.breadth = scan.nextInt();
		
		rec.findArea();
				

	}

}
