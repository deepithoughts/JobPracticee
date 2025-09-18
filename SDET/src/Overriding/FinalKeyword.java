package Overriding;

class Test
{
	final int x=100; 
}

public class FinalKeyword {

	public static void main(String[] args) {
		
		//Once we use the final keyword for a variable we cannot change in the main method while executing
		Test t = new Test();
		//t.x=50;
		System.out.println(t.x); //For this output is 50
		//Once we keep the variable as final the output is 100
	}

}
