package StaticKeyword;

class Emp
{
	int id;
	String name;
	static String comName="TCS";
	
	
	
	Emp(int i,String n)
	{
		id=i;
		name=n;
		
	}
	
	void display()
	{
		System.out.println(id+"  "+name+"  "+comName);
	}
	
}
public class StaticForVariable {

	public static void main(String[] args) {
		
		Emp obj=new Emp(1234,"John");
		Emp obj1=new Emp(8976,"Harry");
		Emp obj2=new Emp(7643,"Tony");
		
		obj.display();
		obj1.display();
		obj2.display();
		

	}

}
