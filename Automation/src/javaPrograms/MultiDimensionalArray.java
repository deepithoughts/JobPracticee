package javaPrograms;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Defining MultiDimensional Array
		int a[][]= {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		
		//Total no of rows
		int row=a.length;	//Here the length funtion has no () bcos length is an property of an Array
		System.out.println(row); //3
		
		//Total no of columns
		int column = a[0].length;
		System.out.println(column); //4
		
		//Print all values in Matrix Form
		//Outer Loop
		for(int i=0;i<row;i++)
		{
			//Inner Loop
			for(int j=0;j<column;j++)
			{
				System.out.print(a[i][j] + "  ");  //Used only print to come in same line
			}
			System.out.println();
		}
		
		
		
		
		
		
		
		
		

		

	}

}
