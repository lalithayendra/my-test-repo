package CoreJava2;

import java.util.Scanner;

public class SwitchEx1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your choice");
		
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Yellow");
			break;
		
		case 2:
			System.out.println("Red");
			break;
		
		case 3:
			System.out.println("Orange");
			break;
		
		case 4:
			System.out.println("Blue");
			break;
		
		case 5:
			System.out.println("White");
			break;
		
		case 6:
			System.out.println("Purple");
			break;
			
			default :
			System.out.println("You have no colors");
			break;
		}

	}

}
