package Assignments;

public class RemoveWhiteSpaceFromaString {

	public static void main(String[] args) {
		//Remove White Space from a String
		
		String s="we l co m e";
		System.out.println(s.length());
		
		//String Result = s.replace(" ", "");
		String Result = s.replaceAll("\\s", ""); //the \\s is used to clear the white spaces
		System.out.println("Result is : "+  Result);
	}

}
