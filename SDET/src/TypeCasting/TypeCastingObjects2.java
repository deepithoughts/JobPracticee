package TypeCasting;

//Rules :

// A b = (C) d ; //Upperclass is class and lowercase are variables

//This is USER DEFINED CLASSES EXAMPLE $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$

class Animal{}
class Dog extends Animal {}
class Cat extends Animal{}

public class TypeCastingObjects2 {

	public static void main(String[] args) {
		
		//Rule 1 and Rule 2 we will get Compile Time Error
		
		//Rule 1: Conversion is valid or not
		//The type of d and c should have some relationship then the conversion is valid
		Animal an = new Dog();
		Cat ct = (Cat) an; //valid as per Rule 1
		
		/*Dog dg= new Dog();
		Cat ct = (Cat)dg; */
		//This conversion is not valid as per Rule 1. There is no relationship between cat and dog

		//Rule 2: Assignment is valid or not
		/*Animal an = new Dog();
		Cat ct = (Cat) an; //Rule1 valid -- Rule is valid bcos assignment cat = (Cat)
		
		Animal an = new Dog();
		Cat ct = (Dog) an; //Rule 2 is not valid here */
		
		//Rule 3: 
		//The underlying object of d should be same or child of c
		//If rule 3 is faile we get run time Error .class but the program will run
		
		Animal an4 = new Dog();
		Cat ct4 = (Cat)an;  //Invalid as per Rule3 
		
		//Rule 1, rule 2, Rule 3
		Animal an5 = new Dog();
		Dog dg = (Dog) an; //Rule 1,2,3 are valid. then this line will be executed
		//Type casting statement is correct
		
		
		
		
		
		
		
		
		
		
	}

}
