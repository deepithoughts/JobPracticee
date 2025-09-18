package TypeCasting;

//TypeCasting for objects
//Parent and child relatioship concepts in Typecasting

class Parent
{
	String name ="John";
	void m1()
	{
		System.out.println("This is from Parent...");
	}
}

class child extends Parent
{
	int id =101;
	void m2()
	{
		System.out.println("This is from child....");
	}
}

public class TrypeCastingObjects1 {

	public static void main(String[] args) {

		//Scenario 1:
		child cd = new child();
		System.out.println(cd.name); //From parent
		cd.m1();
		System.out.println(cd.id); //From child
		cd.m2();
		
		//Scenario 2:
		Parent p = new child(); //This is upcasting--assigning lower values to bigger value
		System.out.println(p.name); //From parent
		p.m1();
		//Here we cannot access the childs variables and methods
		//Even we created object for child ---> The refernce variable is parent. thats the reason
		
		//Scenario 3: Downcasting - trying to put the bigger values to smaller value
		//Downcasting is not preferred
		Parent p1 =new Parent();
		child c1 =(child)p;
		System.out.println(c1.name);
		System.out.println(c1.id);
		c1.m1();
		c1.m2();
		//Here everything is correct but we get Run time Error for Downcasting concepts
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
