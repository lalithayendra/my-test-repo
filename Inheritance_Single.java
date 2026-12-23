package javabasics;

class Z5
{
	void test() 
	{
		System.out.println("single");
	}
}

class Z6 extends Z5
{
	void tea() 
	{
		System.out.println("inheritance");
	}
}
public class Inheritance_Single {

	public static void main(String[] args) {
		
		Z6 obj = new Z6();
		obj.tea();
		obj.test();

	}

}
