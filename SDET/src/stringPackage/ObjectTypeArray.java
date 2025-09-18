package stringPackage;

import java.util.Arrays;

public class ObjectTypeArray {

	public static void main(String[] args) {
		
		//Object is a super class which has multiple data type values
		
		Object a[]=new Object[5];
		a[0]=5;
		a[1]="Hello";
		a[2]='D';
		a[3]=true;
		a[4]=10.5;
		
		System.out.println(Arrays.toString(a));
		
		//Write enhanced for loop to retrieve all data
		for(Object x:a)
		{
			System.out.println(x);
		}
		
		
		
		
		
		
		
	}

}
