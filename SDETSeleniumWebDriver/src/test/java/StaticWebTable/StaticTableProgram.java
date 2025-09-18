package StaticWebTable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableProgram {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)Find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of Rows : " + rows);
		
		//2)Find total number of columns
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//td")).size();
		System.out.println("No of Cols : " + cols);
		
		//3) Read data from specific rows and columns
		/*String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookName);*/
		
		//4)Read data from all rows and columns
		//Use for loop - take the starting row and col number
		/*for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=cols;c++)
			{
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t"); // forward slash gives space
			}
			System.out.println();
		}*/
		
		//5)Print book name where author name is "Mukesh"
		/*for(int r=2;r<=rows;r++)
		{
			String Authorname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			if(Authorname.equals("Mukesh"))
			{
				String Bookname1 = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(Authorname+"\t"+Bookname1);
			}
			
		}*/
		
	
		//6) Find total price of all books
		int total = 0;
		for(int r=2;r<=rows;r++)
		{
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//td[4]")).getText();
			total = total+Integer.parseInt(price);
		}
		System.out.println(total);
		
		
		
		
		
		
		
		
		
		
		
	}

}
