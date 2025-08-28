import java.util.Scanner;

class ExamEligibilityMedical{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Classes held: ");
		int held = sc.nextInt();
		
		System.out.print("Classes attended: ");
		int attended = sc.nextInt();
		
		System.out.print("Medical cause(Y/N): ");
		String medical = sc.next();
		
		String result = (medical.contains("Y")) ?
						"Student is allowed to sit for the exam" : 
						"Student is not allowed to sit for the exam";
		System.out.println(result);
	}
}