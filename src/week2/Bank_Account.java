//Name:Yi-Chun,Lien
//Course Number:ITC-5102
//Student Number:n01745009

package week2;

public class Bank_Account {
	private double balance;
	private double interest;
	public Bank_Account(double b,double i ) {
		balance=b;
		interest=i;
	}
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double b) {
		balance=b;
	}

	public void deposit(int depositAmount) {
		if(depositAmount>0) {
			balance += depositAmount;
			System.out.println("");
		}else {
			System.out.println("Please Enter correct Amount.");
		}
	
	}
	public void withdraw(int withdrawAmount) {
			if(balance>0) {
				balance -=withdrawAmount;
				System.out.println("");
			}else {
				System.out.println("Yon don't have money");
			}
	}

}
