package javabasics;

class C4 {
	void book() {
		System.out.println("Lally");
	}
}
class C5 extends C4 {
	
	void paper() {
		System.out.println("Leobaby");
	}
	void book() {
		System.out.println("Sandeep");
	}
	void test() {
		super.book();
		paper();
		book();
	}
}
public class SuperForMethods {

	public static void main(String[] args) {
		
		C5 obj = new C5();
		obj.test(); 
	
		

	}

}
