package DataAbstractionInterface;

public class MultipleInheritance implements I1,I2 {

	
	public void m2() {
		System.out.println("This is method m2...");
	}

	//Interface methods should be public in default
	public void m1() {
		System.out.println("This is method m1...");		
	}
	
public static void main(String[] args) {
	
	MultipleInheritance mi = new MultipleInheritance();
	mi.m1();
	mi.m2();
	System.out.println(mi.x);
	System.out.println(mi.y);


		
	}

}
