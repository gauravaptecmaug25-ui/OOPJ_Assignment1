import java.util.Scanner;

class AttendenceEligibility{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter total classes held: ");
		int classes = sc.nextInt();
		
		System.out.print("Enter classes attended: ");
		int attended = sc.nextInt();
		
		String eligible = (attended >= 75) ? 
						  "Student is allowed to sit for the exam" :
						  "Student is not allowed to sit for the exam";
		System.out.print(eligible);
		
	}
}