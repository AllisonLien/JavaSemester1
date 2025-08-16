//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

import java.util.Scanner;
public class Assignment1 {

	public static void main(String[] args) {
	Scanner input=new Scanner(System.in);
	String name, address;
	int age,num,total;
	
	System.out.println("Enter your name:");
	name=input.nextLine();
	
	System.out.println("Enter your address:");
	address=input.nextLine();
	
	System.out.println("Enter your age:");
	age=input.nextInt();
	
	System.out.println("How many tickets do you want to buy?");
	num=input.nextInt();
	total=140*num;
	
	System.out.println("Your name is: "+ name+"\nYour address is: "+address+
			"\nYour age is: "+age+"\nTotal price of the tickets is:"+total);
	System.out.println("Your name is: "+ name+"\nYour address is: "+address+
			"\nYour age is: "+age+"\nTotal price of the tickets is:"+total);
	}
	

}
