package wrapperdataconversionjavapackage;

public class WrapperClassDemo {

	public static void main(String[] args) {
		
		//wrapper class examples
		
		//Primitive data types:
		int a =10;
		double b=10.5;
		char c='A';
		boolean d= true;
		
		//Converting the Primitive data types to object type -This is called Auto Boxing
		//Once you convert only u can use in collections.
		//Bcos collections dont support primitive data types instead they support only objects
		
		Integer aobj = a;
		Double bobj=b;
		Character cobj=c;
		Boolean dobj=d;
		
		System.out.println(aobj);
		System.out.println(bobj);
		System.out.println(cobj);
		System.out.println(dobj);
		
		//Converting Óbject type into Primitive Types - This is called Un Boxing
		int intvalue=aobj;
		double bvalue =  bobj;
		char cvalue=cobj;
		boolean dvalue= dobj;
		
		System.out.println(intvalue);
		System.out.println(bvalue);
		System.out.println(cvalue);
		System.out.println(dvalue);

		
		
		
		
		
	}

}
