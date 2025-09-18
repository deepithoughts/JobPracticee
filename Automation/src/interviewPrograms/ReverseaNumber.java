package interviewPrograms;

public class ReverseaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Reverse a Integer number using String Builder concept
		
		int a = 1234;
		
		int b = Integer.parseInt(new StringBuilder(String.valueOf(a)).reverse().toString());
		
		System.out.println(b);

	}

}
