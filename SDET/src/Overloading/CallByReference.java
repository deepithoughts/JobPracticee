package Overloading;

public class CallByReference {

	public static void main(String[] args) {

		Test test = new Test();
		
		//The object is used for reference so test.number
		test.number  = 100;
		
		System.out.println("Before value :" + test.number);
		
		test.m2(test);
		
		System.out.println("After value :" + test.number);

		
	}

}
