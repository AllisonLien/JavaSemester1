package week2;

import java.util.Scanner;

public class Class0522 {

	public static void main(String[] args) {
		/*Scanner sc= new Scanner(System.in);
		String name="";
		int age;
		
		System.out.println("Enter your name");
		name=sc.nextLine();
			
		System.out.println("Enter your age");
		age=sc.nextInt();
		
		int nameLength =name.length()	; 為了緩衝
		char nameChar=name.charAt(0);
		System.out.println("The length of your name is :" + nameLength);
		System.out.println("your short name is :" + nameChar);
		System.out.println("Your name is :" +name.substring(0,3) +" and your age is :"+age); */
		//name.substring(0,3)從第0個字元開始取三個
		Scanner input =new Scanner(System.in);
		String name="";
		int price, quantity;
		
		System.out.println("Enter your product name");
		name=input.nextLine();
		
		System.out.println("Enter the product price");
		price=input.nextInt();
		
		System.out.println("Enter the product quantity");
		quantity=input.nextInt();
		
		System.out.println("the produnt name is " +name + ",the product price is: "+price +"the product quantity is: "+ quantity+
				",and the total price is:" +price*quantity);
	}            

}
