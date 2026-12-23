package TakingIPFromuser;

import java.util.Scanner;

public class SwitchEx {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your choice");
	
		
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("You got outstanding");
			break;
			
		case 2:
			System.out.println("You got exceed expectation");
			break;
			
		case 3:
			System.out.println("You got met expectation");
			break;
			
		case 4:
			System.out.println("You got PIP");
			break;
			
		default:	
			System.out.println("your choice is not in list");
			break;
		
		
		}
		
		

	}

}

