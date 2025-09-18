package Assignments;

public class CountSumofDigit {

	public static void main(String[] args) {

		//Count sum of digits of the given number
		int num = 1234;
		int sum = 0;
		
		while(num>0)
		{
			sum=sum+ num%10; //gives reminder basically the last digit number it gives
			num=num/10; //Gives the quotient, basically elimates the last digit and gives answer
		}
		
		System.out.println("Sum of the given number is :" + sum);
	}

}
