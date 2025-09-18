package javaPrograms;

public class FindEvenOddFromArray {

	public static void main(String[] args) {
		
		//Count no of Even and Odd numbers from an Array
		int a[]= {2,4,5,3,2,6,2,7,1,0,8,3,1};
		int even =0;
		int odd =0;
		
		for(int value:a)
		{
			if(value%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("Even no's : "+ even);
		System.out.println("Odd no's : "+ odd);

	}

}
