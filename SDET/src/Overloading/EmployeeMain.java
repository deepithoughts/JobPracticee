package Overloading;

public class EmployeeMain {

	public static void main(String[] args) {
		
		//Create an object for the Employee class from another program
		Employee emp = new Employee();
		emp.eid=101;
		emp.name="Deepika";
		emp.sal=500000;
		
		emp.display();
	}

}
