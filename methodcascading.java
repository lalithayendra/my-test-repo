package javabasics;

class C1
{
	void test() {
		
		System.out.println("first");
	}
	
	void display() {
		
		System.out.println("second");
	}

	void msg () {
	
		System.out.println("third");
}
	
	void run() {
		
		test();
		display();
		msg();
} 
}
public class methodcascading {

	public static void main(String[] args) {
		
		C1 obj = new C1();
		obj.run();
		
	}

}
