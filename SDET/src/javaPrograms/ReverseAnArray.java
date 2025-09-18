package javaPrograms;

public class ReverseAnArray {

	public static void main(String[] args) {

		//Reverse an Array cannot be achieved through enhanced for loop
		//bcos it starts with index 0 but we need to start from end to reverse
		
		int a[]= {4,1,6,3,0,8};
		
		
		/*for(int i=5;i>=0;i--)
		{
			System.out.println(a[i]);
		}*/
		
		//Write the same code in while loop
		int i=5;
		while(i>=0)
		{
			System.out.println(a[i]);
			i--;
		}	
	}

}
