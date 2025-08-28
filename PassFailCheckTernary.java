import java.util.Scanner;

class PassFailCheckTernary{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter marks: ");
		int marks = sc.nextInt();
		
		String status = (marks>=35) ? "Pass" : "Fail";
		System.out.println(status);
	}
}