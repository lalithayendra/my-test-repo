package ThisKeywordEx;

class P10
{
	P10()
	{
		System.out.println("How r u");
	}
}



class E8 extends P10
{
	int id;
	String name;
	double salary;
	
	E8(int id,String name)
	{
		
		this.id=id;
		this.name=name;
	}
	
	E8(int id,String name,double salary)
	{
		super();
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	void display()
	{
		System.out.println(id+"  "+name+"  "+salary);
	}
	
	
	
}

public class ThisWithSuperEx4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
