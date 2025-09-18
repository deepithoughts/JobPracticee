package AssignmentsSeleniumPrograms;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticTableDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		//1)Login to find flights
		WebElement dropdwnFrom = driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select fromcity = new Select(dropdwnFrom);
		fromcity.selectByIndex(2);
				
		WebElement drpdownTo = driver.findElement(By.xpath("//select[@name='toPort']"));
		Select toCity = new Select(drpdownTo);
		toCity.selectByIndex(4);
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		//Storing the rows in Array
		int rows = driver.findElements(By.xpath("//table[@class='table']//tr")).size();
		System.out.println("No of Rows :" + rows);
		
		//Capturing prices and store in Array
		String pricesArr[]=new String[rows];
		
		for(int r=1;r<=rows;r++)
		{
			String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
		 	pricesArr[r-1]=price; //adding price into array
		}
		
		//Sort the prices and find the lower price flight
		for(String arrvalue:pricesArr)
		{
			System.out.println(arrvalue);
		}
		Arrays.sort(pricesArr); //This will sort the string , so no need to convert to number
		String lowestPrice = pricesArr[0];
		System.out.println("The lowest price is :" + lowestPrice);
		
		//Find the record in having lowest price
		for(int r=1;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
			
			if(price.equals(lowestPrice))
			{
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[1]//input")).click();
				break;
			}

		}
		
		//Fill the details then click on purchase flights
		driver.findElement(By.id("inputName")).sendKeys("John");
		driver.findElement(By.id("address")).sendKeys("1403 American Beauty Ln");
		driver.findElement(By.id("city")).sendKeys("Columbus");
		driver.findElement(By.id("state")).sendKeys("OH");
		driver.findElement(By.id("zipCode")).sendKeys("43240");
		driver.findElement(By.id("creditCardNumber")).sendKeys("6789067345231267");
		driver.findElement(By.id("creditCardYear")).clear();
		driver.findElement(By.id("creditCardYear")).sendKeys("2023");
		driver.findElement(By.id("nameOnCard")).sendKeys("John Canedy");
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		
		//Validation
		String msg=driver.findElement(By.xpath("//h1")).getText();
		
		if(msg.contains("Thank you for your purchase"))
		{
			System.out.println("Success !! Passed");
		}
		else
		{
			System.out.println("Failed");	
		}
	
		driver.quit();
		
		
		
		
		
		
		
		
		
	}

}
