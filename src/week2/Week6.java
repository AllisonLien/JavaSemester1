package week2;
import java.util.Scanner;

public class Week6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter an Interger:");
		int input=sc.nextInt();
		for (int i=0;i<=input+1;i++) {
			for (char ch='A';ch<'A'+i;ch++){
				System.out.print(ch +"  ");
			}
			System.out.println();
		}
		
		for (int i=0; i<5;i++) {
			for (int j=0; j<=i;j++) {
				System.out.print(" 1 ");
			}
		
		}
		for (int c=0; c<=10; c++) {
			System.out.print(c +	" ");
		int	s = 0 ;
		s+=c;
			System.out.println(s);
			
		}
		
	}
}
