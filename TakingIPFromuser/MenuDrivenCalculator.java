package TakingIPFromuser;

import java.util.Scanner;

public class MenuDrivenCalculator {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the first number \n");
		
		int a=sc.nextInt();
		
System.out.println("Enter the second number \n");
		
		int b=sc.nextInt();
		
		System.out.println("Enter the character you want to send as input (+,-,*,/)");
		
		char ch=sc.next().charAt(0);
		
		
		switch(ch)
		{
		case '+':
			
			int r=a+b;
			System.out.println("Sum of two numbers is  "+r);
			break;
			
			
       case '-':
			
			int r1=a-b;
			System.out.println("diff of two numbers is  "+r1);
			break;
			
			
       case '*':
			
			int r2=a*b;
			System.out.println("product of two numbers is  "+r2);
			break;	
			
			
       case '/':
			
			int r3=a/b;
			System.out.println("divisor of two numbers is  "+r3);
			break;	
			
			
	   default:
		   
		   System.out.println("Invalid choice");
		
		
		
		}
		
		
		
		
		

	}

}
