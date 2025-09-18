package javaPrograms;

public class Constructor1 {

	//Constructor name should be same as class name
	//If its not mentioned it is a default Constructor and with no parameter


	//Default Constructor
	Constructor1(){
		System.out.println("Default Constructor");
	}
	
	public static void main(String[] args) {
		Constructor1 c1 = new Constructor1();
		
		//******* Here we didnt call any method with any object refernce created
		//Default constructor will be called here
	}
}
