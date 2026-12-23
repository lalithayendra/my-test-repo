package CoreJava;

public class Conditionalex2 {

	public static void main(String[] args) {
		
		int a=10;
		int b=15;
		int c=5;
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("A is largest number");
			}
			
		}
		else if(b>c)
		{
			if(b>a)
			{
				System.out.println("B is largest number");
			}
		}
		else 
			
			System.out.println("C is largest number");
				
	}

}
