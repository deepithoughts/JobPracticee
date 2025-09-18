package javaPrograms;

public class Array3 {

	static int a[] = {20,30,4,13};	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int b = a[0]; //20
		
		for(int i=0;i<a.length;i++)
		{
			if(b>a[i])
			{
				System.out.println(b);
			}
			else
			{
				System.out.println("Number is not correct");
			}
		}
		

	}

}
