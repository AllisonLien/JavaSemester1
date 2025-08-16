//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

import java.util.Scanner;

public class Lab8 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int []myArray=new int[5];
		System.out.println("Task 1:");
		System.out.println("Enter 5 integer value:");
		for(int i=0;i<5;i++) {
			myArray[i]=sc.nextInt();
		}
		for(int i=0;i<5;i++) {
			System.out.println(myArray[i]+"  ");
		}
		System.out.println("");
		int max=findmax(myArray);
		System.out.println("Task 2:");
		System.out.println("Max = "+max);
		System.out.println("");
		System.out.println("Task 3:");
		System.out.println("Enter the value of n:");
		int n =sc.nextInt(); 
		int[] squres=generateSqures(n);
		for(int i=0;i<n;i++) {
		   System.out.print(squres[i]+"  ");
		}
	}
	public static int findmax(int[] array) {
		int max=array[0];
		for(int i=1;i<5;i++) {
			if(array[i]>max) {
				max=array[i];
			}
		}
		return max;
	}
	public static int[] generateSqures(int n) {
		int[] squres=new int[n];
		for(int i=1;i<=n;i++) {
			squres[i-1]=i*i;
		}
		return squres;
	}
}
