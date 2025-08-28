import java.util.Scanner;

class PositiveNegativeTernary{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a Number: ");
		int num = sc.nextInt();
		
		String status = (num>0) ? "Number is Positive" : 
						(num==0) ? "Number is 0" : 
						"Number is Negative";
		System.out.println(status);
	}
}