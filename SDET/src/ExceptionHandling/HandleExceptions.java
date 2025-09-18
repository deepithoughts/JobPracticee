package ExceptionHandling;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {
		
	//Handle the Exceptions using try and catch block
		
	System.out.println("Program is started....");
	
	Scanner s = new Scanner(System.in);
	
	System.out.println("Input number from user : ");
	int num = s.nextInt();
	
	try
	{
	System.out.println(100/num);
	}
	catch(ArithmeticException e)
	{
		System.out.println("Exception is handled");
		System.out.println(e.getMessage());
	}
	
	System.out.println("Program is completed....");
}
}
