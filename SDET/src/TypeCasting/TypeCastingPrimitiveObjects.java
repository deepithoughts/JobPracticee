package TypeCasting;

//Upcasting - Converting value from smaller to larger -->manual process 
//ex: int->long, float->double

//Downcasting - converting value from larger to smaller - explicitly we shud do
//ex: long-->int, double-->float

public class TypeCastingPrimitiveObjects {

	public static void main(String[] args) {
		
		//Upcasting - automatic  - smaller to larger
		int intvalue=100;
		long longvalue =intvalue;
		System.out.println(longvalue);
		
		float floatvalue=10.5f; //Write literal either uppercase F or lowerCase f
		double doublevalue=floatvalue;
		System.out.println(doublevalue);
		
		//Downcasting- larger to smaller values
		//When downcasting some values will be truncated
		long longvalue1=1000000;
		int intvalue1=(int)longvalue;
		
		double doublevalue1=123.44;
		float floatvalue1=(float)doublevalue;
		
		//Example 1:
		int i =100;
		double d =i;
		System.out.println(i ); //100
		
		//Example 2:
		double d1 =10.5;
		int i1 =(int)d1; //10 //here some values after decimal will be truncated
		System.out.println(i);
		
		

	}

}
