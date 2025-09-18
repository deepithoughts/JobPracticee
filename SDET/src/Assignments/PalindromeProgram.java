package Assignments;

import java.util.Scanner;

public class PalindromeProgram {

	public static void main(String[] args) {
		
		//Palindrome program to reverse a number
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		
		int num = sc.nextInt(); 
		
		int org_num=num;
		int rev=0;
		
		while(num!=0)
		{
			rev=rev*10 + num%10;
			num=num/10;
		}
		System.out.println(rev);
		
		//Use if condition to check palindrome or not
		if(org_num==rev)
		{
			System.out.println("The number is Palindrome");
		}
		else
		{
			System.out.println("The number is not Palindrome");
		}
		
		
		
	}

}
