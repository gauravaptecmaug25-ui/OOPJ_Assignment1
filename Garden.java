import java.util.Scanner;

class Garden{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Length: ");
		int l = sc.nextInt();
		
		System.out.print("Enter Breadth: ");
		int b = sc.nextInt();
		
		String shape = (l == b) ? "Square Garden" : "Rectangle Garden";
		System.out.println(shape);
	}
}