import java.util.Scanner;

class TestScores{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the score of Test1: ");
		int score1 = sc.nextInt();
		
		System.out.print("Enter the score of Test2: ");
		int score2 = sc.nextInt();
		
		String result = (score1 > score2) ? 
						"Test 1 has higher score" :
						"Test 2 has higher score";
						
		System.out.println(result);
	}
}