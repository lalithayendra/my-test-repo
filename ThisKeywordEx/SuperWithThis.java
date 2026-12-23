package ThisKeywordEx;

class P
{
	int x=10;
	
	void display()
	{
		System.out.println("Parent");
	}
	
}

class C10 extends P
{
	int x=20;
	
	void display()
	{
		System.out.println("Child");
	}
	
	
	void test()
	{
		System.out.println(this.x);//20
		System.out.println(super.x);//10
		
		this.display();//child
		
		super.display();///parent
	}
	
}



public class SuperWithThis {

	public static void main(String[] args) 
	{
		C10 obj=new C10();
		obj.test();
		
		

	}

}
