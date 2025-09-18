package ExceptionHandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		
		//Multiple catch blocks for single try block
		System.out.println("Program is started....");
		String su = null;
		try
		{
		System.out.println(su.length());
		}
		
		//Instead specify only one parent exception where it handles the exception
		
		catch(Exception e)
		{
			System.out.println("Exception Handled");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		/*catch(ArithmeticException e)
		{
			System.out.println("Handled Arithmetic Exception");
		}
		catch(NullPointerException e)
		{
			System.out.println("Handled NullPointer Exception");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Handled Arraybounds Exception");
		}*/
		
		System.out.println("Program is completed....");
	}

}
