package javaPrograms;

public class PrintWeeknames {

	public static void main(String[] args) {

		//Print week names based on the number
		//Multiple else if ladder
		
		int week_no=5;
		
		if(week_no==1)
		{
			System.out.println("Sunday");
		}
		else if(week_no==2)
		{
			System.out.println("Monday");

		}
		else if(week_no==3)
		{
			System.out.println("Tuesday");

		}
		else if(week_no==4)
		{
			System.out.println("Wednesday");

		}
		else if(week_no==5)
		{
			System.out.println("Thursday");

		}
		else if(week_no==6)
		{
			System.out.println("Friday");

		}
		else if(week_no==7)
		{
			System.out.println("Saturday");

		}
		else
		{
			System.out.println("Invalid week");
		}
	}

}
