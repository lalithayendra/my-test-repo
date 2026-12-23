package CoreJava;

public class ReverseEx2 {

	public static void main(String[] args) {
		
		
		int n = 234;
		int rev = 0;
		int d;
		
		while(n>0)
		{
			d=n%10;
			rev=rev*10+d;
			n=n/10;
		}
		System.out.println("Reverse of the number is "+rev);
		



	}

}
