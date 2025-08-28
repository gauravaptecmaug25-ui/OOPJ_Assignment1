import java.util.Scanner;

class HighestSalary{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Salary for Company1: ");
		int comp1 = sc.nextInt();
		
		System.out.print("Enter Salary for Company2: ");
		int comp2 = sc.nextInt();
		
		System.out.print("Enter Salary for Company3: ");
		int comp3 = sc.nextInt();
		
		if(comp1 > comp2){
			if(comp1 > comp3){
				System.out.print("Company 1 offers higher Salary");
			}else{
				System.out.print("Company 3 offers higher Salary");
			}
		}else{
			if(comp2 > comp3){
				System.out.print("Company 2 offers higher Salary");
			}else{
				System.out.print("Company 3 offers higher Salary");
			}
		}
	}
}