package Assignments;

public class StringPalindrome {

	public static void main(String[] args) {
		
		//String Palindrome
		String s = "welcome";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("Reverse String is : " + rev);
		
		if(rev.equals(s))
		{
			System.out.println("The given string is Palindrome");
		}
		else
		{
			System.out.println("The given string is not Palindrome");
		}
	}

}
