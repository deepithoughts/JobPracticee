package oopsConcepts;

public class StaticMain {

	public static void main(String[] args) {

		//Creating the main class separately to see how the static variables and methods are accessed
		//from other class
		
		//Since the static variable comes from other class specifiy the class name
		System.out.println(StaticDemo.a);
		StaticDemo.m1();
		
		StaticDemo sd = new StaticDemo();
		sd.m2();
		System.out.println(sd.b);
		
	}

}
