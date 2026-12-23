package CoreJava;

public class ArmstrongEx1 {

	public static void main(String[] args) {
		
		int n=153;
		int t=n;
		int sum=0;
		int d;
		
		while(n>0)
		{
			d=n%10;
			sum=sum+(d*d*d);
			n=n/10;
		}
		if(t==sum)
		{
			System.out.println("Its an Armstrong number");
		}
		else
			
			System.out.println("Its not an Armstrong number");		
	}

}
