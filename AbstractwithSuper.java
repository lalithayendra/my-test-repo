package javabasics;

abstract class W2
{
	int x=5;
	abstract void msg();
	
	void test()
	{
		System.out.println("lol");
	}
}
class W3 extends W2
{
	int x=10;
	void msg()
	{
		System.out.println(x);
		System.out.println(super.x);
	}
}
public class AbstractwithSuper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		W3 obj=new W3();
		obj.msg();
		obj.test();

	}

}
