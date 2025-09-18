package javaPrograms;

public class Constructor2 {

	int id; //Global Variable
	String name; //Global Variable
	String address; //Global Variable
	
	//Default Constructor
		Constructor2(){
			System.out.println("Default Constructor");
		}
		
	//Parameterized Constructor
		Constructor2(int a, String b,String c)
		{
			this.id=a;
			name=b;
			address=c;
		}
		
		//Non Static Method
		public void display()
		{
			System.out.println(id+ " " + name + " " + address);
		}
		
		public static void main(String[] args) {
			//Default Constructor
			Constructor2 c2 = new Constructor2();
			
			//Parameterized Constructor
			Constructor2 c3 = new Constructor2(1,"John","ÜSA");
			c3.display();
			Constructor2 c4 = new Constructor2(2,"Peter","UK");
			c4.display();

			
			
			
			
		}
		
		
}


