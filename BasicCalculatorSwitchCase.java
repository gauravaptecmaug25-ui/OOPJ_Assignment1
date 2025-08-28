import java.util.Scanner;

class BasicCalculatorSwitchCase{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter second number: ");
		int num2 = sc.nextInt();
		
		System.out.print("Enter operator: ");
		String operator = sc.next();
		
		int res;
		
		switch(operator){
			case "+": res = num1 + num2;
					  System.out.println("Result: " + res);
					  break;
			case "-": if(num2 > num1){
						res = num2 - num1;
						System.out.println("Result: " + res);
					  }else{
						  res = num1 - num2;
						  System.out.println("Result: " + res);
					  }
					  break;
			case "*": res = num1 * num2;
					  System.out.println("Result: " + res);
					  break;
			
			case "/": if (num2 != 0) {
						res = num1 / num2;
						System.out.println("Result: " + res);
					  } else {
						System.out.println("Error: Division by zero is not allowed.");
					  }
					  break;
			default : System.out.println("Invalid Operator!");
		}
	}
}