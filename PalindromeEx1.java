package CoreJava;

public class PalindromeEx1 {

	public static void main(String[] args) {
		
		int i=321223;
		int k=i;
		int j;
		int rev=0;
		
		while(i>0)
		{
			j=i%10;
			rev=rev*10+j;
			i=i/10;
		}
		System.out.println("Reverse of num is :" +rev);
		
		if(k==rev)
		{
			System.out.println("its a palindrome");
		}
		else
			
			System.out.println("And its not a palindrome");
			
		
	}

}
