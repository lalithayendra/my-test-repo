package javabasics;

class X3
{
	X3()
	{
		System.out.println("france");
	}
	
	void test()
	{
		System.out.println("newyork");
	}
}
class X4 extends X3
{
	X4()
	{
		super();
		System.out.println("chicago");
	}
	void display()
	{
		System.out.println("rome");
	}
	
}
public class SuperforConstructor2 {

	public static void main(String[] args) {
		
		X4 o=new X4();
		o.display();
		o.test();
		

	}

}
