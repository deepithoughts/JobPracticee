package Overriding;

class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	void m2(int b)
	{
		System.out.println(b);
	}
}

class XYZ extends ABC
{
	void m1(int a) //Method overriding - only implementation is changed here
	{
		System.out.println(a*a);
	}
	void m2(int b)
	{
		System.out.println(b*b);
	}
	void m2(int a ,int b)  //Method Overloading
	{
		System.out.println(a*b);
	}
}

public class OverLoadingVsOverRiding {

	public static void main(String[] args) {

		//Overloading Vs OverRiding
		XYZ xyz = new XYZ();
		xyz.m1(10);
		xyz.m2(2);
		xyz.m2(1, 8);
	}

}
