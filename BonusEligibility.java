import java.util.Scanner;

class BonusEligibility{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Salary: ");
		int salary = sc.nextInt();
		
		System.out.print("Enter years of Service: ");
		int service = sc.nextInt();
		
		float bonus = 0.05f;
		
		float bonusAmount = (service > 5) ? salary*bonus : 0;
		System.out.println("Bonus Amount: " + bonusAmount);
		
	}
}
