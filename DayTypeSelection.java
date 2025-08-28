import java.util.Scanner;

class DayTypeSelection{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter day type (1:Workday, 2:Weekend): ");
		int day = sc.nextInt();
		
		String status = (day == 2) ? 
						"It’s weekend. No work today." :
						"It's workday. Do work today.";
		System.out.println(status);
	}

}