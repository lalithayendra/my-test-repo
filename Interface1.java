package javabasics;

interface V2
{
	void msg();
	void test();
	
}
interface V3
{
	void run();
}

class V4 implements V2,V3
{

	
	public void run() {
		
		System.out.println("Next year in Newyoorkkkk");
	}

	
	public void msg() {
		
		System.out.println("will settle in abroad");
	}

	
	public void test() {
		
		System.out.println("Happy life incoming");
	}
	
}
public class Interface1 {

	public static void main(String[] args) {
		
		V4 obj=new V4();
		obj.run();
		obj.test();
		obj.msg(); 

	}

}
