package StaticKeyword;

class D4 
{
	static String colour="red";
}

class D5 extends D4
{
	static String colour="blue";
	void display()
	{
		System.out.println(colour);
		System.out.println(super.colour);
	}
	
}





public class SuperWithstatic {

	public static void main(String[] args) {
		
		D5 obj=new D5();
		obj.display();
		

	}

}
