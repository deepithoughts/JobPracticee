package javaPrograms;

public class inheritance2 extends inheritance1{

	static int b  =20;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(a);
		System.out.println(b);

		try
		{
			int c =5/0;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println(e);
		}

		System.out.println("Hello JAVA");


	}

}
