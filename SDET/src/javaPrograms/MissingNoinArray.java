package javaPrograms;

public class MissingNoinArray {

	public static void main(String[] args) {

		//Find the missing number in an Array
		int a[]= {1,2,4,5}; //Here from 1 to 5 no range --2 is missing no
		int sum1=0;
				
		for(int i=0;i<=a.length-1;i++)
		{
			sum1=sum1+a[i];
		}
		System.out.println("Total no in the array is :" + sum1);

		int sum2=0;
		for(int i=1;i<=5;i++) //here i=1 as per the number in array, not index value so the loop goes 
		//from starting to ending numbers inside the array
		{
			sum2=sum2+i; //Here we take only i value not array index value
		}
		System.out.println("Total no inside the array  with missing number is :" + sum2);
		
		System.out.println("Missing number is :"+(sum2-sum1));
	}

}
