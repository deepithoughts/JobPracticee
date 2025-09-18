package javaPrograms;

public class MethodOverload1 {
	
	//Method name will be same but parameters will be different 
	//Parameter type should also be different  	-- Method Overloading	

	public void ram(int a, int b)
	{
		System.out.println("Ïnt");
	}
	public void ram(int c,String d)
	{
		System.out.println("Ïnt and String");
	}
	
	public static void main(String args[])
	{
		MethodOverload1 mo1 = new MethodOverload1();
		mo1.ram(2, 3);
		mo1.ram(4, "Hello");
	}

}
