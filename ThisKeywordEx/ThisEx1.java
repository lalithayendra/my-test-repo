package ThisKeywordEx;

class E2
{
	int id;
	String name;
	double salary;
	
	E2(int id,String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	
	
	void display()
	{
		System.out.println(id+" "+name+" "+salary);
	}
	
}


public class ThisEx1 {

	public static void main(String[] args) {
		
		E2 obj=new E2(1234,"Harry",90000f);
		obj.display();
		
		
		
		

	}

}
