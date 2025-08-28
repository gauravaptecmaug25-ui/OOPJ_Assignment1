import java.util.Scanner;

class EvenOddLockers{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Locker Number: ");
		int num = sc.nextInt();
		
		String locker = (num%2==0) ? "Even locker number" : "Odd locker number";
		
		System.out.println(locker);
	}
}