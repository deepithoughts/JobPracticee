package javaPrograms;

import java.util.Arrays;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		//Approach1: Declaring and adding values
		int a[]= new int[5];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		
		//Approach2..Store n number of values
		int a1[]= {1,2,4,5,6,8};
		
		//Approach 3--find the value of an array
		System.out.println(a.length);
		
		//Read single value from an array
		System.out.println(a[2]);
		
		//Read multiple values from an array
		System.out.println(Arrays.toString(a)); //[1, 2, 3, 4, 5]
		
		//Normal For loop...
		for(int i=0;i<5;i++)  //Array is 5 so write i<=4 or i<5 both are correct
			//or write i<=a.length-1 bcos total 5 but index starts from 0 so its 4...5-1=4
			//or i<a.length ..gives i<5
		{
			System.out.println(a[i]);
		}
		
		//Enhanced For loop..for each loop.....Mostly used in Arrays and collections 
		for(int x:a)
		{
			System.out.println(x);
		}
		
	}

}





