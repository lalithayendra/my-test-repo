package CoreJava2;

import java.util.Scanner;

public class SwitchEx2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your fav FRIENDS Character");
		
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Racheal");
			break;
		
		case 2:
			System.out.println("Joey");
			break;
		
		case 3:
			System.out.println("Monica");
			break;
		
		case 4:
			System.out.println("Pheobe");
			break;
		
		case 5:
			System.out.println("Chandler");
			break;
		
		case 6:
			System.out.println("Ross");
			break;
			
			default :
			System.out.println("How can you not like FRIENDS???????????");
			break;
		}

	}

}
