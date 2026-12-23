package PrivateAccessModifier;

class V1
{
	private int x=20;
	private void display()
	{
		System.out.println(x);
	}
}



public class PrivateEx2 {

	public static void main(String[] args) {
		
       V1 obj=new V1();
       obj.display();
		
		
		
	}

}
