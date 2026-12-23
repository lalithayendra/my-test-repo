package javabasics;

class Y1
{
	int sum(int a, int b)
	{
		
		return b+a;
		
	}
}
class Y2 extends Y1
{
	int diff(int c, int d)
	{
		return c-d;
	}
}
class Y3 extends Y2
{
	int mul(int e, int f)
	{
		return e*f;
	}
}
public class Inheritance_MultiLevel1 {

	public static void main(String[] args) {
		
		Y3 obj=new Y3();
		System.out.println(obj.diff(15, 6));
		System.out.println(obj.mul(8, 5));
		System.out.println(obj.sum(4, 23));

	}

}
