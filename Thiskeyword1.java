package javabasics;

class X5
{
		int id;
		String empname;
		double salary;
		
		X5(int id,String empname)
		{
			this.id=id;
			this.empname=empname;
		}
		
		X5(int id,String empname, double salary)
		{
			this(id,empname);
			this.salary=salary;
		}
		
		void display()
		{
			System.out.println(id+" "+empname+" "+salary);
		}
}
public class Thiskeyword1 {

	public static void main(String[] args) {
		
		X5 obj=new X5(10, "lol");
		obj.display();
		
		X5 obj1=new X5(10, "lol", 897867);
		obj1.display();
		

	}

}
