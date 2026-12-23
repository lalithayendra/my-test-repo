package CoreJava;

public class PalindromeEx2 {

	public static void main(String[] args) {


		int num=14541;
		int t=num;
		int rev=0;
		int d;
		
		while(num>0)
		{
			d=num%10;
			rev=rev*10+d;
			num=num/10;
		}
		
		if(t==rev)
		{
			System.out.println(rev+ " is a palindrome");
		}
		else
		{
			System.out.println(rev+ " is not a palindrome");
		}
		

	}

}
