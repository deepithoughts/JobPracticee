package javaPrograms;

public class EH4 {

	public static void main(String[] args) {
		
		int a[] = new int[5];
		
		try {
			a[7]=10; //ArrayIndexOutOfBoundsException
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Exception Handled");
	}

}
