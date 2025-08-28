import java.util.Scanner;

class TrafficSignal{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter traffic light color: ");
		String color = sc.nextLine();
		
		switch(color){
			case "Red": System.out.println("Stop");
						break;
			case "Yellow": System.out.println("Get Ready");
						break;
			case "Green": System.out.println("Go");
						break;
			default: System.out.println("Invalid Color!");
		}
	}
}