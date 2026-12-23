package javabasics;


class C9
{
	static int square(int a, int b) 
	{
		int area = a*b;
		return area;
		
	}
}
public class StaticForMethod2 {

	public static void main(String[] args) {
		
		System.out.println(C9.square(12,12));

	}

}
