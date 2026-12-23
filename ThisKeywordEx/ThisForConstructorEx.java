package ThisKeywordEx;

class P6
{
	P6()
	{
		System.out.println("Hello");
	}
}




class D5 extends P6
{
	int id;
	String name;
	
	D5(int id)
	{
		
		this.id=id;
		
	}
	
	D5(int id,String name)
	{
		super();
		this(id);
		
		
		this.name=name;
		
	}
	
	
}


public class ThisForConstructorEx {

	public static void main(String[] args) {
		

	}

}
