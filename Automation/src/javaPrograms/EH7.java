package javaPrograms;

public class EH7 {

		public static void a(int age)
		{
			try
			{
				if(age<18)
				{
					throw new ArithmeticException();
				}
				else
				{
					System.out.println("Eligible");
				}
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}
		
		
	
	public static void main(String[] args) throws InterruptedException,ArithmeticException,NullPointerException,Exception
		{
			Thread.sleep(2000);
			a(15);
			a(19);
		
	}

}
