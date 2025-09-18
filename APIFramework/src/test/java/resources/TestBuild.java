package resources;

import pojo.Employee;

public class TestBuild {
	
	public Employee EmployeePayLoad(int id,String empname,int empage,int empsal)
	{
		Employee ge = new Employee();
		ge.setEmployee_age(empage);
		ge.setEmployee_name(empname);
		ge.setEmployee_salary(empsal);
		ge.setId(id);
		return ge;
	}
	
	
	
	

}
