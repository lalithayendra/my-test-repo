package StaticKeyword;

class E1
{
	int id;
	String eName;
	static String cName="CTS";
	
	E1(int i,String e)
	{
		id=i;
		eName=e;
		
	}
	
	static void change()
	{
		cName="igate";
	}
	
	void display()
	{
		System.out.println(id+"  "+eName+"  "+cName);
	}
	
	
	
	
}
public class StaticMethodEx {

	public static void main(String[] args) 
	{
		E1 obj=new E1(1234,"Harry");
		E1 obj1=new E1(5678,"Matt");
		E1 obj2=new E1(8765,"Henry");
		
		obj.change();
		obj1.display();
		obj.display();
		obj2.display();
		

	}

}
