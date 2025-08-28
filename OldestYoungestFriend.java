import java.util.Scanner;

class OldestYoungestFriend {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the age of Friend1: ");
        int fAge1 = sc.nextInt();

        System.out.print("Enter the age of Friend2: ");
        int fAge2 = sc.nextInt();

        System.out.print("Enter the age of Friend3: ");
        int fAge3 = sc.nextInt();

        int oldest = Math.max(fAge1, Math.max(fAge2, fAge3));
        int youngest = Math.min(fAge1, Math.min(fAge2, fAge3));

        System.out.print("Oldest: ");
        if (fAge1 == oldest) {
			System.out.print("Friend1 ");
		}
        if (fAge2 == oldest) {
			System.out.print("Friend2 ");
		}
        if (fAge3 == oldest) {
			System.out.print("Friend3 ");
		}
        System.out.println();

        System.out.print("Youngest: ");
        if (fAge1 == youngest) {
			System.out.print("Friend1 ");
		}
        if (fAge2 == youngest) {
			System.out.print("Friend2 ");
		}
        if (fAge3 == youngest) {
			System.out.print("Friend3 ");
		}
    }
}