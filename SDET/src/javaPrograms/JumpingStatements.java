package javaPrograms;

public class JumpingStatements {

	public static void main(String[] args) {
		//Jumping statements can be used with any loops 
		/*for(int i=1;i<=10;i++)
		{
			if(i==5)
			{
				break;
			}
			System.out.println(i);
		}*/
		
		//Continue program
		/*for(int i=1;i<=10;i++)
		{
			if(i==5)
			{
				continue;
			}
			System.out.println(i);
		}*/
		
		//Skip 3,5,7 and write the program
		for(int i=1;i<=10;i++)
		{
			if(i==3 || i==5 ||i==7)
			{
				continue;
			}
			System.out.println(i);
		}
		
		
		
		
		
		
		
		
	}

}
