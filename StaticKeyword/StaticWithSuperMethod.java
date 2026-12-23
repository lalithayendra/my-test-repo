package StaticKeyword;

class D6
{
	static void display()
	{
		System.out.println("Hello");
	}
}

class D7 extends D6
{
	void test()
	{
		System.out.println("This is test");
	}
	
	static void display()
	{
		System.out.println("Hello how ru");
	}
	
	
	void run()
	{
		display();
		test();
		super.display();
	}
	
	
	
	
}



public class StaticWithSuperMethod {

	public static void main(String[] args) {
		
		D7 obj=new D7();
		obj.run();
		

	}

}
