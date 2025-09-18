package Overloading;

public class BoxMain {

	public static void main(String[] args) {
		
		Box b = new Box();
		System.out.println(b.volume());
		
		Box b1 = new Box(10.2,3.5,4.0);
		System.out.println(b1.volume());
		
		Box b2 = new Box(55.4);
		System.out.println(b2.volume());

	}

}
