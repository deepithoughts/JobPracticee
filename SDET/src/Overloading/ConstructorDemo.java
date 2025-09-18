package Overloading;

public class ConstructorDemo {
	
	int x;
	int y;
	
	ConstructorDemo() //Default Constructor
	{
		x=100;
		y=200;
	}
	
	ConstructorDemo(int a,int b)
	{
		x=a;y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	


	public static void main(String[] args) {

		//Default Cosntructor
		ConstructorDemo cd = new ConstructorDemo();
		cd.sum();
		
		//Parameterized Constructor
		ConstructorDemo cd2 = new ConstructorDemo(1,2);
		cd2.sum();
		
	}

}
