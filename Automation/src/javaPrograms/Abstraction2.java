package javaPrograms;

public class Abstraction2 extends Abstraction1 {
	
	//Here add unimplemented methods
	//Add implementation details here
	public void eat() {
		System.out.println("Please eat");
	}

	
	public static void main(String[] args) {
		Abstraction2 a2 = new Abstraction2();
		a2.eat(); //We give the implementation details here
		a2.a();
	}

	
	
	

}
