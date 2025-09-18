package resources;

//Enum is a special class in java which has a collections of constants and methods

public enum APIResources {
	
	GetEmployeeAPI("api/v1/employees"),
	GetoneEmployeeAPI("api/v1/employee/1"),
	CreateEmployeeAPI("api/v1/create"),
	UpdateEmployeeAPI("api/v1/update/21"),
	DeleteEmployeeAPI("api/v1/delete/2");
	
	
	private String resource;
	
	APIResources(String resource)
	{
		this.resource=resource;
	}
	
	public String getResource()
	{
		return resource;
		
	}
	

}
