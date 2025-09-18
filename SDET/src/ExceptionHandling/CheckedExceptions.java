package ExceptionHandling;

import java.io.FileInputStream;
import java.io.IOException;

public class CheckedExceptions {

	public static void main(String[] args) throws IOException {
		
		System.out.println("Program is started..");
		System.out.println("Program is progress..");
		
		//Write the code here or use throws declaration
		/*try 
		{
			FileInputStream file=new FileInputStream("C:\\file.txt");
		}
		catch (FileNotFoundException e) {
		
			e.printStackTrace();
		}
		*/
		
		//Use throws add declaration approach
		FileInputStream file=new FileInputStream("C:\\Users\\nages\\OneDrive\\Desktop\\file.txt");
		System.out.println(file.read());

		System.out.println("Program is completed..");
		
	}

}
