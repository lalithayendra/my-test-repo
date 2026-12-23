package CoreJava;

public class FibonocciEx2 {

	public static void main(String[] args) {
		int num1=3, num2=4,num3;
		int count=15;
		
		System.out.print(num1+" "+num2);
		for (int i=5;i<count;i++)
		{
			num3=num1+num2;
			System.out.print(" "+num3);
			num1=num2;
			num2=num3;
		}

	}

}
