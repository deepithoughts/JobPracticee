package ExceptionHandling;

import java.util.Scanner;

//Un checked Exception

public class ExceptionsDemo {

	public static void main(String[] args) {
		
		System.out.println("Program is started....");
		
		Scanner s = new Scanner(System.in);
		//Example 1:
		/*System.out.println("Input number from user : ");
		int num = s.nextInt();
		System.out.println(100/num);*/ //Arithmetic Exception
		
		//Example 2:
		/*int a[]= new int[5];
		System.out.println("Enter the position (0-4)");
		int pos=s.nextInt();
		
		System.out.println("Enter the value..");
		int value=s.nextInt();
		a[pos]=value;//Arryaindexoutofbounds Exeception
		//After exceptio the below lines are not executed
		System.out.println(a[pos]); */
		
		//Example 3:
		String s4= "12345";
		int num1 = Integer.parseInt(s4); //NumberFormatExecption
		System.out.println(num1);
		
		//Example 4 : 
		String su = null;
		System.out.println(su.length()); //NullpointerExecption
		
		
		
		System.out.println("Program is ended");
	}

}
