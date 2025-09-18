package Assignments;

public class PrintWeekNames {

	public static void main(String[] args) {

		//Print weekname using Switch case
		
		String weekname= "Thursday1";
		
		switch(weekname)
		{
		case "Sunday" : System.out.println("Week No is 1");break;
		case "Monday" : System.out.println("Week No is 2");break;
		case "Tuesday" : System.out.println("Week No is 3");break;
		case "Wednesday" : System.out.println("Week No is 4");break;
		case "Thursday" : System.out.println("Week No is 5");break;
		case "Friday" : System.out.println("Week No is 6");break;
		case "Saturday" : System.out.println("Week No is 7");break;
		default: System.out.println("Invalid Week No");
		}
	}

}
