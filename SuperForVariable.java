package javabasics;

class X1
{
	int a=10;
	
}
class X2 extends X1
{
	int a=12;
	
	void test()
	{
		System.out.println(a);
		System.out.println(super.a);
	}
	
}

public class SuperForVariable {

	public static void main(String[] args) {
		
		X2 o=new X2();
		o.test();

	}

}
