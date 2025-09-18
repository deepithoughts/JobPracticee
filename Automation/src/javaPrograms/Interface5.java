package javaPrograms;

public class Interface5 extends InheritanceProgram3 implements Interface3,Interface4 {

	//This class will implement the Interface and Extends the Inheritance
	
	public void a() {
		System.out.println("A Method");
	}

	
	public void b() {
		System.out.println("B Method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Interface5 i5 = new Interface5();
		i5.a();
		i5.b();
		System.out.println(i5.rollno);

	}


}
