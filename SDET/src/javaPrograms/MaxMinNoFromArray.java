package javaPrograms;

public class MaxMinNoFromArray {

	public static void main(String[] args) {

		//Find the maximum and minimum number from an Array
		/*int a[]= {50,30,40,70,60};
		int max=a[0]; //here max value is 50
		
		for(int i=1;i<a.length;i++) //here i starts from 1 bcos a[0] value is already assigned
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("The maximum number is :" + max);*/
		
		//Write the code for finding a minimum number from an Array
		
		int a[]= {50,100,40,10,60};
		int min=a[0]; //here max value is 50
		
		for(int i=1;i<a.length;i++) //here i starts from 1 bcos a[0] value is already assigned
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("The maximum number is :" + min);
	}

}
