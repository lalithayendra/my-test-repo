package javabasics;

class Z2
{
	void test(int a, int b)
	{
		int c= a + b;
		System.out.println("sum is "+c);
	}
}
public class method3 {

	public static void main(String[] args) {
		
		Z2 obj=new Z2();
		obj.test(3, 2);
	}

}
