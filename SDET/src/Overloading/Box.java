package Overloading;

public class Box {
	
	//Example of Method and Constructor Overloading
	double height,width,depth;
	
	Box() //Default Constructor
	
	{
		height=width=depth =0;
	}
	
	Box(double w,double h,double d) //Parameterized constructor
	{
		height =h;
		width=w;
		depth=d;
	}
	
	Box(double len)
	{
		width=height=depth=len;
	}
	
	double volume()
	{
		 return (height*width*depth); 
	}

}
