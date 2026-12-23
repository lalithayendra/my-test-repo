package javabasics;

class Z7
{
	void summer()
	{
		System.out.println("mango");
	}
}

class Z8 extends Z7
{
	void winter()
	{
		System.out.println("Orange");
	}
}

class Z9 extends Z8
{
	void rainy()
	{
		System.out.println("Guava");
	}
}
public class Inheritance_multiLevel {

	public static void main(String[] args) {
		
		Z9 obj = new Z9();
		obj.summer();
		obj.winter();
		obj.rainy();
		
	}

}
