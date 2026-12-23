package StaticKeyword;

class D13
{
	static void test2()
	{
		System.out.println("Hiii r u fine");
	}
}


class D12
{
	static
	{
		System.out.println("Hello");
	}
	
	static
	{
		System.out.println("Hi");
	}
	
	static void display()
	{
		System.out.println("Hi");
	}
}



public class StaticforBlockEx2 {

	public static void main(String[] args) {
		
	//	D12.display();
		
		D13.test2();
		
		

	}

}
