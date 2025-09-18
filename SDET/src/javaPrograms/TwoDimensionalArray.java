package javaPrograms;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		//Approach1
		/*int a[][]=new int[3][2];
		//adding values
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;*/
		
		//Approach2 declaring and adding values
		
		int a1[][]= {{100,200},{300,400},{500,600}};
		
		//Find size of an Array
		//System.out.println(a.length);
		//System.out.println(a[0].length); //returns no of columns
		
		
		//Read a specific value from an array
		//System.out.println(a[1][1]); //400
		
		//Read all the data 2D array using looping concepts ..classic for loop
		for(int i=0;i<=a1.length-1;i++)  //increment rows..i<=2 also be written	
		{
			for(int j=0;j<=a1[i].length-1;j++) //column incrementation
			{
				System.out.print(a1[i][j]+ "  "); //give only to print in same line and in matrix form
			}
			System.out.println(); //empty sysout to move to next line
		}
		
		//Enahnced for loop
		//index is not followed here in enhanced for loop
		//arr[] is specified bcos array can have multiple values
		for(int arr[]:a1) // here it will take whole row 100,200,then it comes to second row 
		//a1 has 100,200 it stores in arr[] which can store multiple values
		{
			for(int x:arr) //here 100,200 in arr will stores in x and x gets printed
			{
				System.out.print(x + " ");
			}
			System.out.println();
		}
		
		
		
	}
	

}
