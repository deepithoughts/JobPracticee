package javaPrograms;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		
		//Instead of giving values gives mention dynamically
		//Use Scanner method to get values dynamically
		
		
		//Integer
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number :" );
		int a =sc.nextInt();
		System.out.println("Given value is:" + a);
		
		//Decimal
		System.out.println("Enter the number :" );
		double a1 =sc.nextDouble();
		System.out.println("Given value is:" + a1);
		
		//String
		System.out.println("Enter the number :" );
		String a2 =sc.next();
		System.out.println("Given value is:" + a2);
		
	}

}
