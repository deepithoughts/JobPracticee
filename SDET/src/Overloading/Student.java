package Overloading;

public class Student {
	
	int sid; //Global Variable
	String sname;
	
	void printStudentData()
	{
		System.out.println(sid+" " + sname);
	}

	//If we want to perform some operations we can use methods
	
	void setStudentName(int id,String name) //Local Variable
	{
		sid=id;
		sname = name;
	}

	//Constructors are same as class name
	//Constructors doesnt return anything not even void
	//Mostly constructors are called.it is used for assigning the variables
	Student(int id,String name)
	{
		sid=id;
		sname=name;
	}
}
