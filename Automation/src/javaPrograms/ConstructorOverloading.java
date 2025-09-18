package javaPrograms;

public class ConstructorOverloading {
	
	//Constructor Overloading
	ConstructorOverloading()
	{
		System.out.println("No Parameter");
	}
	
	ConstructorOverloading(int s)
	{
		System.out.println("Int Parameter");
	}
	
	ConstructorOverloading(String s)
	{
		System.out.println("String Parameter");
	}
	
	public static void main(String[] args) {
		ConstructorOverloading c3 = new ConstructorOverloading();
		ConstructorOverloading c4 = new ConstructorOverloading(1);
		ConstructorOverloading c5 = new ConstructorOverloading("Selenium");
	}
	
	

}
