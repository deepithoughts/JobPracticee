package Assignments;

public class CountEvenorOddNumber {

	public static void main(String[] args) {
		
		//Count how many odd and even numbers are in the given number
		int num =123456;
		int even_count=0;
		int odd_count=0;
		
		while(num>10)
		{
			int rem=num%10; //This gives the reminder,basically eliminates the last number
			if(rem%2==0)
			{
				even_count++;
			}
			else
			{
				odd_count++;
			}
			
			num=num/10; //This gives the quotient
		}
		
		System.out.println("Even number count :" + even_count);
		System.out.println("Odd number count :" + odd_count);

		
	}

}
