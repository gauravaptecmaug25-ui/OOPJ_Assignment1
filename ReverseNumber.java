import java.util.Scanner;

class ReverseNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the 4-Digit Number: ");
		String num = sc.nextLine();
		String rev = "";
		
		for(int i = num.length() - 1; i >= 0; i--){
			rev += num.charAt(i);
		}
		
		System.out.println(rev);
	}
}