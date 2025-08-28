import java.util.Scanner;

class MessageCharacter{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a character: ");
		String character = sc.next();
		
		switch(character){
			case "A": System.out.println("You selected option: " + character);
					break;
			case "B": System.out.println("You selected option: " + character);
					break;
			case "C": System.out.println("You selected option: " + character);
					break;
			case "D": System.out.println("You selected option: " + character);
					break;
			case "E": System.out.println("You selected option: " + character);
					break;
			default: System.out.println("Invalid Option");
		}
	}
}