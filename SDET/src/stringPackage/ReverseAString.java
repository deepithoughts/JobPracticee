package stringPackage;

import java.util.Arrays;

public class ReverseAString {

	public static void main(String[] args) {

		//Method1 to reverse a string
		String a  = "Deepika";
		String rev="";
		
		for(int i=a.length()-1;i>=0;i--)
		{
			rev=rev+a.charAt(i);
		}
		System.out.println("Reverse String is :" + rev);
		
		//Method 2 - converting string to an char array
		String v = "Dhanvanth";
		String rev1="";
		
		char[] b=v.toCharArray(); //This will convert the string to char array
		System.out.println(Arrays.toString(b));
		
		for(int j=b.length-1;j>=0;j--) //here we converted string to array so only length will come 
			//not length()
		{
			rev1=rev1+b[j];  //Here string is converted to array so a[i] it will store the values
		}
		
		System.out.println("Reverse String is :" + rev1);
		
		//Method 3 - Reverse a string with builtin methods
		//using stringbuffer()
		
		StringBuffer u = new StringBuffer("Welcome");
		System.out.println(u.reverse());
		
		//Method 4 - using StringBuilder
		StringBuilder f= new StringBuilder("Selenium");
		System.out.println(f.reverse());
		
		
		
		
		
		
		
		
		
		
	}

}
