package Overriding;

public class Animal {

	String color = "White";
	
	void eat()
	{
		System.out.println("Eating....");
	}
	
	//Creating a Parent class constructor
	Animal()
	{
		System.out.println("This is Animal ......");
	}
	
	//Parameterized Constructor
	Animal(String name)
	{
		System.out.println(name);
	}
}

class Dog extends Animal
{
	Dog()
	{
		System.out.println("This is Dog....");
	}

	String color = "Black";
	
	//Child class Constructor
	
	void eat()
	{
		//If i need the parent class method to be invoked use SUPER Keyword
		super.eat();
		
		//The below line will give answer from the child class i.e latest answer
		//System.out.println("Eating Breakfast");
	}
	
	void displaycolor()
	{
		//If we want parent class variable white to be printed use SUPER Keyword
		System.out.println(super.color);
		
		//Here the child class extends parent class but the latest child class value
		//Black color only be printed
		//System.out.println(color);
	}
	
	Dog(String name)
	{
		super(name);
		//Pass the cow value to child, child will apply to parent class
	}
}