import java.util.Scanner;

public class CharacterTypeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);

        String result = 
            (Character.isLetter(ch)) ? "Alphabet" :
            (Character.isDigit(ch))  ? "Digit" : "Special Character";

        System.out.println(result);

    }
}
