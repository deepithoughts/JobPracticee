package Assignments;

public class CountOcuurenceofString {

	public static void main(String[] args) {
		
		//Count the Occurences of a character in  a String
		
		String s = "Java Program";
		System.out.println(s.length());
		
		int count=0;
		
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='a') { 
				count++;
		}
		
	}
		System.out.println("Count is : " + count);

}
}
