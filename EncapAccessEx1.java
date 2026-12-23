package javabasics;

public class EncapAccessEx1 {

	public static void main(String[] args) {
		
		EncapsulationEx1 obj = new EncapsulationEx1();
		obj.setId(10);
		System.out.println(obj.getId());
		obj.setJob("QA");
		System.out.println(obj.getJob());
		obj.setName("Lally");
		System.out.println(obj.getName());

	}

}
