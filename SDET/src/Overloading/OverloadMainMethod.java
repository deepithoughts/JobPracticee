package Overloading;

public class OverloadMainMethod {
	
	void main(int a) //1
	{
		System.out.println(a);
	}
	 
	void main(int a,int b)  //2
	{
		System.out.println("Sum is :" + (a+b));
	}

	public static void main(String[] args) {

		//Main method can be overloaded and original main method is run under Run Configuration
		OverloadMainMethod ov = new OverloadMainMethod();
		ov.main(10);
		ov.main(30, 40);
		
	}

}
