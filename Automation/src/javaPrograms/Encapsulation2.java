package javaPrograms;

public class Encapsulation2 extends Encapsulation1 {
	
	//final method
	//The code is commented to show the ex that final method cannot be inherited and used here
	/*final void d()
	{
		System.out.println("Final Method");
	}*/
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Encapsulation2 e2 = new Encapsulation2();
		e2.setName("Selenium");
		System.out.println(e2.getName());

	}

}
