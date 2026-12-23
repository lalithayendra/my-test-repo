package CoreJava2;

import java.util.Scanner;

public class StringasInput {

	public static void main(String[] args) {


		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String str=sc.nextLine();
		
		int x=str.length();
		
		String str2=str.repeat(3);
		
		System.out.println("length of the string is "+x);
		System.out.println(str2);

	}

}
