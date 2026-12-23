package javabasics;

class C6 
{
	int empid;
	String empName;
	static String compName="Google";
	
	C6(int i, String n)
	{
		empid=i;
		empName=n;
	}
	
	void Display() {
		
		System.out.println(empid+"  "+empName+"  "+compName);
		
	}
	
}
public class StaticForVariable {

	public static void main(String[] args) {
		
		C6 obj = new C6(123, "lally");
		C6 obj1 = new C6(456, "Leo");
		C6 obj2 = new C6(789, "Lalitha");
		
		obj.Display();
		obj1.Display();
		obj2.Display();
		

	}

}
