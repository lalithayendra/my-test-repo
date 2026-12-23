package javabasics;

abstract class W
{
	void display()
	{
		System.out.println("HI");
	}
	
	void test()
	{
		System.out.println("Hello");
	}
	abstract void msg();
}

class W1 extends W
{
	void msg() {
		
		System.out.println("holaa");
		
	}
	
}

public class AbstractClass {

	public static void main(String[] args) {
		
		W1 obj=new W1();
		obj.msg();
		obj.display();
		obj.test();

	}

}
