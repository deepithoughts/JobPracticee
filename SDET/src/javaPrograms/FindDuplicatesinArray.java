package javaPrograms;

public class FindDuplicatesinArray {

	public static void main(String[] args) {
		
		//Find no of duplicates in an Array
		int a[]= {2,4,5,3,2,6,2,7,1,0,8,3,1};
		int num=1;
		int count=0;
		
		//normal for loop
		/*for(int i=0;i<=a.length-1;i++)
		{
			if(num==a[i])
			{
				count++;
			}
		}
		
		System.out.println("Number of times repeated is :" + count);*/
		
		//Enhanced for loop
		for(int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}
		
		System.out.println("Number of times repeated is :" + count);

	}

}
