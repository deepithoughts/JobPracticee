package Assignments;

public class CountDigitsinNumber {

	public static void main(String[] args) {

		//Count no of digits in a given number
		int num =123456;
		/*int count = 0;
		
		while(num>0)
		{
			num=num/10; //This divides the number and eliminates the last digit 
			and save remaining number
			count++;
		}
		System.out.println("Total digits is :" + count);*/
		
		//2nd Way
		System.out.println(String.valueOf(num).length());
		
		//3rd Way
		String s = Integer.toString(num);
		System.out.println(s.length());
		
	}

}
