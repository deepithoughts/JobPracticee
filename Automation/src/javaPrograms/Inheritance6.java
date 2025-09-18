package javaPrograms;

public class Inheritance6 extends Inheritance5{
	
	public void multiply(int x,int y)
	{
		z=x*y;
		System.out.println(z);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Declaring the value for variable here
		int x=20, y=10;
		
		Inheritance6 i6 = new Inheritance6();
		i6.add(x,y);
		i6.substract(30,20);
		i6.multiply(x,y);
		

	}

}
