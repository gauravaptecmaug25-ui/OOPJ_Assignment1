import java.util.Scanner;

class MessageNumber{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		switch(num){
			case 1: System.out.println("You selected option: " + num);
					break;
			case 2: System.out.println("You selected option: " + num);
					break;
			case 3: System.out.println("You selected option: " + num);
					break;
			case 4: System.out.println("You selected option: " + num);
					break;
			case 5: System.out.println("You selected option: " + num);
					break;
			default: System.out.println("Invalid Option");
		}
	}
}