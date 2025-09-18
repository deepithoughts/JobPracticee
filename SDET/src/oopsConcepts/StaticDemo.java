package oopsConcepts;

public class StaticDemo {
	
	static int a=10;  //It is a static variable
	int b=20; //Non static variable
	
	static void m1() //Static method
	{
		System.out.println("This is static method");
	}
	
	void m2() //Non - Static method
	{
		System.out.println("This is non static method");
	}
	
	//Non-static have no restrictions to call static and non static variables and methods
	void m()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}

	//This will execute bcos the main method and other methods are in same class
	//so it knew from where the variables and methods are coming from 
	/*public static void main(String[] args) {

		//Static methods and static variables can be accessed without creating object
		System.out.println(a);
		m1();
		StaticDemo sd = new StaticDemo();
		sd.m2();
		System.out.println(sd.b);
		
	}*/

}

