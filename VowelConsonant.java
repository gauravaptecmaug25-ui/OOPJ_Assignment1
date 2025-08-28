import java.util.Scanner;

class VowelConsonant{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a character: ");
		String c = sc.nextLine();
		
		if(c.contains("A") || c.contains("E") || c.contains("I") || c.contains("O")||
			c.contains("U") || c.contains("a") || c.contains("e") || c.contains("i") ||
			c.contains("o") || c.contains("u"))
		{
			System.out.print("Vowel");
		}else{
			System.out.print("Consonant");
		}
	}
}