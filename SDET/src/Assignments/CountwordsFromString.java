package Assignments;

public class CountwordsFromString {

	public static void main(String[] args) {
		
		//Count words from a String
		String s = "Welcome to Java";
		int count=1; //Here count is 1 mentioned as one word is counted
		
		for(int i=0;i<s.length()-1;i++)
		{
			//if((s.charAt(i)==' ') && (s.charAt(i+1)!=' ')) //Both will work
			 if((s.charAt(i)==' '))
			{
				count++; //words get incremented
			}
		}
		System.out.println("No of words counted are :" + count);
		
		
		
	}

}
