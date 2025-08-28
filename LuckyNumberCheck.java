import java.util.Scanner;

class LuckyNumberCheck{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter 4-Digit Number: ");
		String num = sc.nextLine();
		
		int A = num.charAt(0);
		int B = num.charAt(1);
		int C = num.charAt(2);
		int D = num.charAt(3);
		
		String lucky = (A+B == C+D) ? "Lucky Number" : "Not a Lucky Number";
		System.out.println(lucky);
	}
}