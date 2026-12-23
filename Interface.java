package javabasics;

interface V
{
	int x=10;
	int y=20;
	void test();
}
class V1 implements V
{
	public void test()
	{
		System.out.println(x);
	}
}
public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		V ref = new V1();
		ref.test();

	}

}
