package Overriding;

//Now everything is fine
//When we change the Method or variable and class with Final Keyword we cannot use it or extend it
//Error will be thrown

class Test1
{
	void m1()
	{
		System.out.println("This is Test1");
	}
}

class Test2 extends Test1
{
	void m1()
	{
		System.out.println("This is Test2.....");
	}
}


public class FinalKeywordMethodandClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
