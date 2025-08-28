import java.util.Scanner;

class BasicCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter Operator (+, -, *, /): ");
        String operator = sc.next();

        int res;

        if (operator.equals("+")) {
            res = num1 + num2;
            System.out.println("Result: " + res);
        } else if (operator.equals("-")) {
            res = num1 - num2;
            System.out.println("Result: " + res);
        } else if (operator.equals("*")) {
            res = num1 * num2;
            System.out.println("Result: " + res);
        } else if (operator.equals("/")) {
            if (num2 != 0) {
                res = num1 / num2;
                System.out.println("Result: " + res);
            } else {
                System.out.println("Error: Division by zero is not allowed.");
            }
        } else {
            System.out.println("Invalid Operator");
        }
    }
}
