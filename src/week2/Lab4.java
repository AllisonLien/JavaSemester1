//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

 import java.util.Scanner;
public class Lab4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number=input.nextInt();
		if (number % 2 == 0) {
			System.out.println("The number " + number + "is even");
		}
			else {
			System.out.println("The number " + number + "is odd");
		}
		if (number%4 ==0 && number%5==0) {
			System.out.println("Is "+ number +" divisible by 4 and 5? True");
		}
			else {
			System.out.println("Is "+ number +" divisible by 4 and 5? Flase");
		}
		if (number%4 ==0 || number%5==0) {
			System.out.println("Is "+ number +" divisible by 4 and 5? True");
		}
			else {
			System.out.println("Is "+ number +" divisible by 4 and 5? Flase");
		}
		if ((number%4 ==0 || number%5==0) && !(number%4 ==0 && number%5==0)) {
			System.out.println("Is "+ number +" divisible by 4 and 5? True");
		}
			else {
			System.out.println("Is "+ number +" divisible by 4 and 5? False");
		}
	}
}
