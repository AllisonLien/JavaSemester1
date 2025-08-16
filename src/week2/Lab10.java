//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009
package week2;
import java.util.Scanner;
public class Lab10 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int num;
		do {
			  System.out.println("Choose the shape to fine the area");
	            System.out.println("1. Circle");
	            System.out.println("2. Rectangle");
	            System.out.println("3. Exit");
	            System.out.println("");
	            System.out.print("Enter the choice: ");
	            num=sc.nextInt();
	           switch (num) {
	           case 1:
	        	   System.out.print("Enter the radius of the Circle: ");
                   double radius = sc.nextDouble();
                   Circle circle = new Circle(radius);
                   System.out.println("Circle Area: " + circle.getArea());
                   System.out.println("");
                   break;
	           case 2:
	        	   System.out.print("Enter the length of the Rectangle: ");
	        	   double len=sc.nextDouble();
                   System.out.print("Enter the width of the Rectangle: ");
                   double wid=sc.nextDouble();
                   Rectangle rectangle= new Rectangle(len,wid);
                   System.out.println("Rectangle Area: " + rectangle.getArea());
                   System.out.println("");
                   break;   
	           case 3:
	        	   System.out.println("Thank you!");
	        	   System.out.println("");
	           }         
		}while (num !=3);
	}
}
