package javabasics;

class C2
{
	C2()
	{
		System.out.println("Hello");
	}
	
	void display()
	{
		System.out.println("Mam");
	}
	
}
class C3 extends C2
{
	C3()
	{
		super();
		System.out.println("Hi Lallyy");
	}
	void test()
	{
		System.out.println("How are you");
	}
}
public class SuperForConstructor {

	public static void main(String[] args) {
		
		C3 obj = new C3();
		obj.test();
		obj.display();
		
	}

}
