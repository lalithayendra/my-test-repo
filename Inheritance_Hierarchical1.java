package javabasics;

class Y4
{
	void train()
	{
		System.out.println("Passengers");
	}
}

class Y5 extends Y4
{
	void flight()
	{
		System.out.println("Rich Passengers");
	}
}

class Y6 extends Y4
{
	void cruise()
	{
		System.out.println("Ultra Rich Passengers");
	}
}
public class Inheritance_Hierarchical1 {

	public static void main(String[] args) {
		
		Y6 obj = new Y6();
		obj.cruise();
		obj.train();
		
		

	}

}
