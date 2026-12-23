package ThisKeywordEx;

class E6
{
	int id;
	String name;
	double salary;
	
	E6(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	
	E6(int id,String name,double salary)
	{
		this(id,name);
		this.salary=salary;
	}
	
	void display()
	{
		System.out.println(id+"  "+name+"  "+salary);
	}
	
	
	
}


public class ThisKeywordEx2 {

	public static void main(String[] args) {
		
		
		E6 obj=new E6(1234,"Harry",90000);
		obj.display();
		

	}

}
