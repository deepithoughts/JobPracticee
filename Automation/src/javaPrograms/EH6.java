package javaPrograms;

public class EH6 {
	
	public static void main(String[] args) {
		
		try {
			int a =20/2;
			}
		finally
		{
			System.out.println("Finally will execute always");
		}
		
		try {
			int a=5/0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Exeception Handled");
	}

}
