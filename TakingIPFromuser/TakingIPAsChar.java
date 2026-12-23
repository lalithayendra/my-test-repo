package TakingIPFromuser;

import java.util.Scanner;

public class TakingIPAsChar {

	public static void main(String[] args) {
		
		System.out.println("Enter the character to be input");
		
		Scanner sc=new Scanner(System.in);
		
		char ch=sc.next().charAt(1);
		
		System.out.println("The character entered by you is  "+ch);
		
		

	}

}
