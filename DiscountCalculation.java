import java.util.Scanner;

class DiscountCalculation{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the purchase amount: ");
		int amount = sc.nextInt();
		float discount = 0.1f;
		
		float cost = (amount > 1000) ? amount - (amount*discount) : amount;
		System.out.println("Final Cost after Discount: " + cost);
	}
}