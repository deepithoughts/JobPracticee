package Assignments;

public class FindEvenorOddfromArray {

	public static void main(String[] args) {
		
		//Find the Even and odd number from an Array
		int a[]= {1,2,3,4,5,6,7,8};
		
		//1st Approach
		/*int count=0;
		for(int i=0;i<=a.length-1;i++)
		{
			count=a[i]%10;
			
			if(count%2==0)
			{
				System.out.println("Ëven number is :" + count);
			}
			else
			{
				System.out.println("Odd number is :" + count);
			}*/
		
		//2nd Approach
		for(int i=0;i<=a.length-1;i++)
		{
			
			if(a[i]%2==0)
			{
				System.out.println("Even :" + a[i]);
			}
			else
			{
				System.out.println("Odd :" + a[i]);
			}
			
		//3rd Approach enhanced for loop
		for(int arr:a)
		{
			if(arr%2==0)
			{
				System.out.println("Even1 :" +arr);
			}
			else
			{
				System.out.println("Odd1 :" + arr);
			}
		}
		
		}
		
	}

}
