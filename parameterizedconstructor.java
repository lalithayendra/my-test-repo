package javabasics;

class L4
{
	int id;
	String empname;
	double salary;
	
	L4(int i,String en)
	{
		id=i;
		empname=en;
	}
	
	L4(int j,String e,double s)
	{
		id=j;
		empname=e;
		salary=s;
	}
	
	void display()
	{
		System.out.println(id+" "+empname+" "+salary); 
	}
	
	
	
}
public class parameterizedconstructor {

	public static void main(String[] args) {
		
		L4 obj=new L4(18,"Leo");
		L4 obj1=new L4(18,"Leo",180000);
		obj.display();
		obj1.display();

	}

}
