package Assignments;

public class CountWordsfromString1 {

	public static void main(String[] args) {

		String str = "Welcome to the Java tutorials";
		String strArray[]=str.split(" ");
		System.out.println("The number of words in a string is " + strArray.length);
	}

}
