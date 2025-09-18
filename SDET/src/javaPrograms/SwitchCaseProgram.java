package javaPrograms;

public class SwitchCaseProgram {

	public static void main(String[] args) {
		
		//If u have more number of statements use Switch case statements
		int week=40;
		
		switch(week)
		{
		//If case 1 is true it will break and come out of the entire switch case block thats y break is important
		case 1:System.out.println("Sunday");
		break;
		case 2:System.out.println("Monday");
		break;
		case 3:System.out.println("Tuesday");
		break;
		case 4:System.out.println("Wednesday");
		break;
		default:
			System.out.println("Invalid Week number");
		}
	}

}
