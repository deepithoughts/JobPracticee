package javaPrograms;

public class MethodOverride7 {
	
	//Method Overriding
	
	public static void main(String args[])
	
	{
		//Here creating an object for method5 class and using the reference to method6
		//**** check here we didnt extend any class near method7,bcos method 5 and method 6 already extended
		
		MethodOverride5 mo5 = new MethodOverride6();
		mo5.cook(); // if method is in child class it will give the result using child class--java concept
		mo5.eat();
		mo5.handwash();
	
		
	}
}