//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

import java.util.Scanner;
public class BankAccountUser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Name and CustomerId to access your Bank account:");
		String input=sc.nextLine();
		String[] parts=input.split(" ");
		String name=parts[0];
		String customerId=parts[1];
		System.out.println("Welcome "+name);
		System.out.println("Your ID: " + customerId);
		Bank_Account ma= new Bank_Account(0,0.1);
		System.out.println("**************************");
		String ans;
	
		System.out.println("a. Check Balance");
		System.out.println("b. Deposit Amount");
		System.out.println("c. Withdraw Amount");
		System.out.println("d. Exit");
	
		do {
		System.out.println("**************************");
		System.out.println("Choose an option");
		ans=sc.nextLine();
		switch (ans) {
		case "a":
			System.out.println("Current Balance is: " + ma.getBalance());
			break;
		case "b":
			System.out.println("Enbter a amount to deposit:");
			int depositAmount=sc.nextInt();
			ma.deposit(depositAmount);
			sc.nextLine();
			break;
		case "c":
			System.out.println("Enter a amount to Withdraw");
			int withdrawAmount=sc.nextInt();
			ma.withdraw(withdrawAmount);
			sc.nextLine();
			break;
		case "d":
			System.out.println("Thank your for using our banking services");
		}
		}	while (!ans.equals("d"));
	
		sc.close();
}
}
	