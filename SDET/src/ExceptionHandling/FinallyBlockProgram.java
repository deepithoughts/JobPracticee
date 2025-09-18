package ExceptionHandling;

public class FinallyBlockProgram {

	public static void main(String[] args) {
		//Finally will execute defenitely once
		//We can write finally only once
		
		//Scenario 1:
		//Exception occured, catch block handled ---> finally block will execute
		/*String s = null;
		try
		{
			System.out.println(s.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("Exception Handled");
		}
		finally
		{
			System.out.println("Entered in to finally block");
		}*/
		
		//Scenario 2: 
		//Exception occured, catch block NOT handled --> finally block will execute
		/*String s = null;
		try
		{
			System.out.println(s.length());
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Handled");
		}
		finally
		{
			System.out.println("Entered in to finally block");
		}*/
		
		//Sceanrio 3:
		//Exception does not occured, catch block ignored ----> finally block will execute
		String s1 = "Welcome";
		try
		{
			System.out.println(s1.length());
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Handled");
		}
		finally
		{
			System.out.println("Entered in to finally block");
		}
		
	}

}
