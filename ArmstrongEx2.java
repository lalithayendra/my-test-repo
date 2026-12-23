package CoreJava;

public class ArmstrongEx2 {

	public static void main(String[] args) {
		int num=987;
		int i=num;
		int sum=0;
		int d;
		
		while(num>0) {
			d=num%10;
			sum=sum+(d*d*d);
			num=num/10;
		}
		
		if(i==sum)
		{
			System.out.println("its an armstrong number");
		}
		else
			
			System.out.println("Its not an Armstrong number");		

	}

}
