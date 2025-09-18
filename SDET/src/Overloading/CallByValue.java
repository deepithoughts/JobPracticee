package Overloading;

public class CallByValue {

	public static void main(String[] args) {

		//Using the Test class for example 
		Test test = new Test();
		
		int number =100;
		
		System.out.println("Before value :" + number);
		
		test.m1(number);
		
		System.out.println("After value :" + number);

	}

}
