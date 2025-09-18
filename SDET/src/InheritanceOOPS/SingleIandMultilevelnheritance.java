package InheritanceOOPS;


	
	//Single Inheritance
	class A //Parent Class
	{
		int a;
		void display()
		{
			System.out.println(a);
		}
	}
	
	class B extends A //child class
	{
		int b;
		void show()
		{
			System.out.println(b);
		}
	}
	
	class c extends B
	{
		int c;
		void print()
		{
			System.out.println(c);
		}
		
	}
	
	public class SingleIandMultilevelnheritance {

	public static void main(String[] args) {
		
		/*B bobj = new B();  //This is an example of single level inheritance
		bobj.a=10;
		bobj.b=20;
		
		bobj.display();
		bobj.show();*/
		
		//This is an example of multi-level inheritance A=B=C
		c cobj = new c();
		cobj.c=100;
		cobj.b=200;
		cobj.a=300;
		
		cobj.display();
		cobj.print();cobj.show();
		
		
	}

}
