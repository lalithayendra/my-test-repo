package PrivateAccessModifier;

public class X2 
{
	
	private int x=20;
	private void display()
	{
		System.out.println(x);
	}
	
	
	

	public static void main(String[] args) {
		
		X2 obj=new X2();
		obj.display();
		
		

	}

}
