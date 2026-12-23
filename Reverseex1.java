package CoreJava;

public class Reverseex1 {

	public static void main(String[] args) {
		
		int num = 15234;
		int d;
		int rev=0;
		
		while(num>0)
		{
			d = num%10;
			rev = rev*10+d;
			num = num/10;
		}
		
		System.out.println("Reverse of num is :" +rev);

	}

}
