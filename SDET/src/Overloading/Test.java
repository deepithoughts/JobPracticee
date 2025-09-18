package Overloading;

public class Test {
	
	//Call by Value Example Program
	//The original value of number is not changed, the copy of the 
	//variable shared to the methods are updated
	
	int number;
	
	void m1(int number)
	{
		number =  number +10;
		System.out.println("The number in method is : "+ number);
	}
	
	//Call by Refernce
	//Here the original value will get impacted
	
	void m2(Test t)
	{
		t.number = t.number+10;
		System.out.println("Value of the number :" + number);
	}

}

