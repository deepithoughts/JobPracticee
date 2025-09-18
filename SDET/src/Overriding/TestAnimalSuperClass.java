package Overriding;

public class TestAnimalSuperClass {

	public static void main(String[] args) {

		/*Dog dg = new Dog();
		dg.displaycolor();
		dg.eat();*/
		
		
		//Constructor will be invoked at the time of object creation
		//Both Parent and Child class Constructor will be called
		Dog dg = new Dog();
		
		//Call Parameterized Constructor
		Dog dg1 = new Dog("Cow"); //Childclass isinvoked
		
		//If u want super class Constructor use SUPER keyword

	}

}
