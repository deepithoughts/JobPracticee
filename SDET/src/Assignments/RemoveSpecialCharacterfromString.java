package Assignments;

public class RemoveSpecialCharacterfromString {

	public static void main(String[] args) {

		//Remove special character from a String
		
		String s = "wel&&^^%%*())*come";
		System.out.println(s.length());
		
		String Result= s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(Result);
	}

}
