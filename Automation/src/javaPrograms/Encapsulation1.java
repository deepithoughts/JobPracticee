package javaPrograms;

public class Encapsulation1 {
	
	//Wrapping data and code into a single unit is called Encapsulation
	
	String name; //Global Variable
	int b; //Global Variable
	final int c =2; //Final variable
	
	public void a ()
	{
		//c=6; //Here the Final Variable cannot be changed. This is an Ex
	}
	
	//Final Method
	final void d()
	{
		System.out.println("Final Method");
	}
	
	public void setName(String s)
	{
		this.name=s; //Refers Gloabl variable
		this.b=4;
		System.out.println(b);
		System.out.println(c);
	}
	
	public String getName()
	{
		return name;
	}
	
	
	
	
}
