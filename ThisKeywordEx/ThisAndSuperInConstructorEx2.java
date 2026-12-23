package ThisKeywordEx;

class P5
{
	int a=20;
	
	P5()
	{
		System.out.println("Parent Constructor");
	}
}

class C6 extends P5
{
	int a=30;
	
	C6()
	{
		super();
		this();
		System.out.println(this.a);
	}
}





public class ThisAndSuperInConstructorEx2 {

	public static void main(String[] args) {
		

	}

}
