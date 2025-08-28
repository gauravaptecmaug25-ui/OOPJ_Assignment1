import java.util.Scanner;

class GradePecentage{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Percentages: ");
		int percentage = sc.nextInt();
		
		if(percentage >= 90){
			System.out.println("Grade: A+");
		}else if (percentage > 75 && percentage < 90){
			System.out.println("Grade: A");
		}else if (percentage > 65 && percentage < 76){
			System.out.println("Grade: B+");
		}else if (percentage > 50 && percentage < 66){
			System.out.println("Grade: B");
		}else if (percentage > 35 && percentage < 51){
			System.out.println("Grade: C");
		}else{
			System.out.println("Grade: Fail");
		}
	}
}