package Assignments;

public class Smallestof3Numbers {

	public static void main(String[] args) {
		
		//Smallest of 3 numbers using if..else statements
		
		int a =1, b =4,c=8;
		
		if(a<b && a<c)
		{
			System.out.println("A is the smallest number");
		}
		else if(b<a && b<c)
		{
			System.out.println("B is the smallest number");
		}
		else
		{
			System.out.println("C is the smallest number");

		}
	}

}
