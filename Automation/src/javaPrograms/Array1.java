package javaPrograms;

public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Declaring an Array
		int a[]=new int[5];
		
		//Print the length of an Array
		System.out.println(a.length);
		
		//Print Default value of an Array
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
		//Assigning value of an Array
		a[0]=33;
		a[1]=43;
		a[2]=45;
		a[3]=11;
		a[4]=90;
		System.out.println(a[3]);
		//a[5]=88;
		
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
	}
	

}
