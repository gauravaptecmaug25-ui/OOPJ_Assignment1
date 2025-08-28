import java.util.Scanner;

class Transaction{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the amount: ");
		float amount = sc.nextFloat();
		
		String transaction = (amount > 0) ? "Deposit Transaction" : "Withdrawal Transaction";
		System.out.println(transaction);
	}
}