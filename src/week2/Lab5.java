//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

import java.util.Scanner;
public class Lab5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Student Name:Yi-Chun,Lien   Student TD:N01745009");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an integer number: ");
		int input=sc.nextInt();
		for (int i=1; i<=input;i++) {
			for(int j=1;j<=i;j++) {
				if (i %2==1) {
					System.out.print(j%2+" ");
				}else {
					System.out.print((j+1)%2+" ");
				}
				
		}
			System.out.println();
	}
	}
}
