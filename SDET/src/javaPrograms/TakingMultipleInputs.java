package javaPrograms;

import java.util.Scanner;

public class TakingMultipleInputs {

	public static void main(String[] args) {
		
		//Taking multiple inputs from keyboard
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number :" );
		int a =sc.nextInt();
		
		System.out.println("Enter the number :" );
		int b =sc.nextInt();
		
		System.out.println("sum of two numbers are :" +(a+b) );
	}

}
