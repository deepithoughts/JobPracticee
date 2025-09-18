package InterviewPrograms;

public class Swap2Numbers {

	public static void main(String[] args) {
		
		int a =10, b=20;
		
		System.out.println("Before swapping :" + a +"  " + b);
		
		//Logic 1 using Third Variable
		/*int t=a;
		a=b;
		b=t;*/
		
		//Logic 2 -Use arithmetic operator and not using 3rd variable
		/*a=a+b; //10+20=30 ..so a =30
		b=a-b; //30-20=10 ..so b =10
		a=a-b; //30-10 =20 ..so a=20 latest value*/
		
		//Logic 3 - Use * and / Without using 3rd variable
		//Dont use this logic if any of the variable is Zero
		/*a=a*b; //10*20=200 ...so a =200
		b=a/b; //200/20=10...so b=10
		a=a/b; //200/10=20...so a = 20 ..take the latest value*/
		
		//Logic4
		//int a =10,b=20;
		b=a+b-(a=b); //the condition works from right to left
		//so b value is assigned to a ..so a=20, then a+b=10+20=30 ...so30-20=10,b =10
		
		System.out.println("After swapping :" + a +"  " + b);

	}

}
