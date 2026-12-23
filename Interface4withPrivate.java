package javabasics;

interface V9
{
	private void test()
	{
		System.out.println("private method in interface");
	}
	
	default void msg()
	{
		test();
	}
}

class V8 implements V9
{
	
}
public class Interface4withPrivate {

	public static void main(String[] args) {
		
		V9 ref = new V8();
		ref.msg();
		

	}

}
