package InheritanceOOPS;

//Hierarchy Inheritance can have one parent and more child

class parent //Parent class
{
	void display(int a)
	{
		System.out.println(a);
	}
}

class child1 extends parent //Child 1 class
{
	void show(int b)
	{
		System.out.println(b);
	}
}

class child2 extends parent //Child 2 class
{
	void print(int c)
	{
		System.out.println(c);
	}
}




public class HierarchyInheritance {

	public static void main(String[] args) {

		//Hierarchy Inheritance
		child1 c1 = new child1();
		c1.display(100);
		c1.show(90);
		
		child2 c2 = new child2();
		c2.display(200);
		c2.print(50);
	}

}
