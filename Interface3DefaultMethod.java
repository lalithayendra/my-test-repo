package javabasics;

interface V6 
{
	default void test()
	{
		System.out.println("default method");
	}
}
class V7 implements V6
{
	
}
public class Interface3DefaultMethod {

	public static void main(String[] args) {

		V6 ref=new V7();
		ref.test();
		

	}

}
