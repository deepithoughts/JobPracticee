package javaPrograms;

public class MethodOverride4 extends MethodOverride3 {

	public void run()
	{
		System.out.println("Youre am Running");

	}

	public static void main(String args[])
	{
		MethodOverride4 m4 = new MethodOverride4();
		m4.run();

		MethodOverride3 m3 = new MethodOverride3();
		m3.run();
	}

}
