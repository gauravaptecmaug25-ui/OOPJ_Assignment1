import java.util.Scanner;

class MenuBasedArithmeticOperations{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Select operation (1-Addition, 2-Subtraction): ");
		int operation = sc.nextInt();
		
		System.out.print("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2 = sc.nextInt();
		
		int result = (operation == 1) ? num1+num2 : num1-num2;
		System.out.println("Result: " + result);
	}

}