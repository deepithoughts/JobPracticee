package javaPrograms;

public abstract class Abstraction1 {
	
	static int a =5; //static variable
	int b=9; //Global VAriable
	final int c =10; //final variable
	
	//abstract method
	//only Abstract class has both abstract and non-abstract methods
	//The implementation details are hidden
	//No body is allowed in Abstraction
	public abstract void eat();
	
	//Non-Abstract Method
	public void a()
	{
		System.out.println("Non- Abstract Method");
	}
	

}
