package DataAbstractionInterface;

import java.awt.Rectangle;

interface Shape
{
	int length=10; //By default it is final and static so no need to mention
	int width =20;	//Always assign the value for a variable bcos its final by default so value shud be assigned

	//Abstract method
	//Here it is public modifier by default but no need to mention
	void circle(); //Doesnt have implementation details
	
	 //Default method if no access modifier is specified
	//It should have implementation details
	
	default void square() //default is lower access modifier
	{
		System.out.println("This is square default method");
	}

	//Static methods should have implementaion inside interface
	static void rectangle()
	{
		System.out.println("This is static rectangle method	");
	}

}

public class InterfaceDemo implements Shape
{
	
	 //Add implementation for circle. for the above other methods already they have implementation
	//Here we need to specify the access modifier since its public by default inside interface
	public void circle() {
		System.out.println("This is abstract methods");
	}
	
	void triangle()
	{
		System.out.println("This is triangle....");
	}

	public static void main(String[] args) {
		
		//Scenario 1 -->Created Object for the class
		InterfaceDemo id = new InterfaceDemo();
		id.circle(); //Abstarct
		id.square(); //default
		id.triangle(); //class method
		Shape.rectangle(); //We cannot call the static methods directly in main method here bcos it comes from Interface
		//so use interface name and call
		System.out.println(Shape.length+Shape.width);
		
		//Scenario2 -->Create Refernce variable for Interface
		//Only variables created through interface only we can access
		//Not the class methods we can access
		Shape sh = new InterfaceDemo();
		sh.circle();
		sh.square();
		//sh.rectangle() // static method not possible
		Shape.rectangle();
		//sh.traingle() //Not possible bcos we craeted object for interface and not for class
		
	}

	

}
