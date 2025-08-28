import java.util.Scanner;

class DivisibilityCheck{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number: ");
		int num = sc.nextInt();
		
		if(num%2 == 0){
			System.out.println("Divisible By 2");
		}else{
			System.out.println("Not Divisible By 2");
		}
		
		if(num%3 == 0){
			System.out.println("Divisible By 3");
		}else{
			System.out.println("Not Divisible By 3");
		}
		
		if(num%5 == 0){
			System.out.println("Divisible By 5");
		}else{
			System.out.println("Not Divisible By 5");
		}
	}
}