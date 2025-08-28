import java.util.Scanner;

public class DivisibilityCheckTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        String by2 = (num % 2 == 0) ? "Divisible by 2" : "";
        String by3 = (num % 3 == 0) ? "Divisible by 3" : "";
        String by5 = (num % 5 == 0) ? "Divisible by 5" : "";
        String none = (num % 2 != 0 && num % 3 != 0 && num % 5 != 0) 
                        ? "Not divisible by 2, 3, or 5" 
                        : "";

        if (!by2.isEmpty()) System.out.println(by2);
        if (!by3.isEmpty()) System.out.println(by3);
        if (!by5.isEmpty()) System.out.println(by5);
        if (!none.isEmpty()) System.out.println(none);

    }
}
