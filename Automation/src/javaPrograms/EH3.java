package javaPrograms;

public class EH3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Selenium";
		
		try {
			int  i= Integer.parseInt(s); //NumberFormatException
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		System.out.println("Exception Handled");
	}

}
