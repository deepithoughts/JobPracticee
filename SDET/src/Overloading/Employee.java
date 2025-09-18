package Overloading;

public class Employee {
	
	//Without main method
	int eid;
	String name;
	int sal;
	
	void display()
	{
		System.out.println(eid);
		System.out.println(name);
		System.out.println(sal);

	}
	
	//Without main class and create object thorugh another class and acquire it unless if its from same package
	//else import the package and use it
/*	public static void main(String[] args) {
		
		Employee emp = new Employee();
		emp.eid=101;
		emp.name="Deepika";
		emp.sal=500000;
		
		Employee emp1 = new Employee();
		emp1.eid=102;
		emp1.name="Dhanvanth";
		emp1.sal=100000;
		
		emp.display();
		emp1.display();

		
	}*/

}
