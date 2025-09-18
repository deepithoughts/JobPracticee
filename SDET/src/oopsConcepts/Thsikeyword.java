package oopsConcepts;

public class Thsikeyword {
	
	//This keyword represents class name
	
	int x, y ; //Class variables / Instance Variables
	
	void setData(int x, int y)
	{
		this.x=x;  //This.x is from class variables and x after = is from method
		this.y=y;
	}
	
	void display()
	{
		System.out.println(x + " " + y);
	}

	public static void main(String[] args) {
		
		Thsikeyword th = new Thsikeyword();
		th.setData(10,20);
		th.display();
		

		
	}

}
