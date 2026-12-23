package ProtectedEx1;

public class MyTest1 {
	
	protected int x=20;
	
	protected void display()
	{
		System.out.println(x);
	}
	

	public static void main(String[] args) {
		
		MyTest1 obj=new MyTest1();
		obj.display();
		

	}

}
