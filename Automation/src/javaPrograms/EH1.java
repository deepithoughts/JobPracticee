package javaPrograms;

public class EH1 {
	
	//Exception Handling Program
	public static void main(String[] args) {
		
		try {
			int a =5/0;
			}
		catch(ArithmeticException a)
		{
			a.printStackTrace(); //Print complete Exception info
			System.out.println(a);
		}
		catch(NullPointerException n)
		{
			System.out.println(n);
		
		}
		catch(ArrayIndexOutOfBoundsException b)
		{
			System.out.println(b);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		
		System.out.println("Exception Handled");
		
	}

}
