package Overriding;

//Overriding can applied for any type of Inheritance
//That should have minimum one parent and child class - The signature cannot be changed
//But the implementation details inside can be changed

class Bank
{
	double roi()
	{
		return 0;
	}
}

class icici extends Bank
{
	double roi()
	{
		return 10.5;
	}
}

class sbi extends Bank
{
	double roi()
	{
		return 15.5;
	}
}

public class OverridingDemo {

	public static void main(String[] args) {
		
		icici ic = new icici();
		System.out.println(ic.roi());
		
		sbi sb = new sbi();
		System.out.println(sb.roi());
		
	}

}
