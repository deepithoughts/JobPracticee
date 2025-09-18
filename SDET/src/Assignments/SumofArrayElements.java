package Assignments;

public class SumofArrayElements {

	public static void main(String[] args) {
		//Find the sum of array elements
		int a[]= {1,2,3,4,5};
		int sum=0;
		
		//1st Approach
		/*for (int i=0;i<=a.length-1;i++)
		{
			if(a[i]>0)
			{
				sum=sum+a[i]%10;
				a[i]=a[i]/10;
			}
		}
		System.out.println("The sum of array elements are:" + sum);*/

		//2nd Approach
		/*for (int i=0;i<=a.length-1;i++)
		{
			sum=sum+a[i];
		}
		System.out.println("The sum is :"+ sum);*/
		
		//Enhanced for loop
		for(int value: a)
		{
			sum=sum+value;
		}
		System.out.println(sum);

	}

}
