package javaPrograms;

public class MethodOverride2 extends MethodOverride1 {
	
	//Method Overriding
	
	//Here if both the parents and child class has same methods ,Child class gets first preference and that method will be executed
	public void eat()
	{
		System.out.println("I am Eating");
	}
	
	public static void main(String args[])
	{
		MethodOverride2 mo2= new MethodOverride2();
		mo2.eat();
	}

}
