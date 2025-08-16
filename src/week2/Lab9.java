//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

import java.util.Scanner;


public class Lab9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the numner of players:");
		int player=sc.nextInt();
		sc.nextLine();
		
		String [][] scorecard=new String[player][2];
		for (int i=0;i<player;i++) {
			System.out.println("Enter the name of Player "+(i+1)+":");
			scorecard[i][0]=sc.nextLine();
			
			System.out.println("Enter the score of Player "+(i+1)+":");
			scorecard[i][1]=sc.nextLine();
		}
		System.out.println("");
		System.out.println("Player scorecard:");
		System.out.println("Player"+"    "+"Score");
		for (int i=0;i<player;i++) {
			System.out.println(scorecard[i][0]+"      "+scorecard[i][1]);
		}
		
	}

}
