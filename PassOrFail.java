import java.util.Scanner;

class PassOrFail{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Marks: ");
		int marks = sc.nextInt();
		
		String result = (marks >= 35) ? "Student has Passed" : "Student has Failed";
		System.out.println(result);
	}

}