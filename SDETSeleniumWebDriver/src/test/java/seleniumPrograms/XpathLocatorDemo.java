package seleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocatorDemo {
	

	public static void main(String[] args) {

		//Launch Browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//Xpath with single attribute
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("T-shirt");
		
		//Xpath with multiple attributes
		driver.findElement(By.xpath("//input[@placeholder='Search'][@name='search']")).sendKeys("T-shirt");
		
		//Xpath with "and" "or" operator
		driver.findElement(By.xpath("//input[@placeholder='Search' and @name='search']")).sendKeys("T-shirt");
		driver.findElement(By.xpath("//input[@placeholder='Search' or @name='search']")).sendKeys("T-shirt");
		
		//Xpath with text() method -- text() doesnt have attribute it has only InnerText
		driver.findElement(By.xpath("//*[text()='MacBook']")).click();
		boolean displaystatus = driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
		System.out.println(displaystatus);
		
		//Xpath with Contains() -- dont give =
		driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("T-shirts");
		
		//Xpath with Starts-with -- dont give =
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]")).sendKeys("T-shirts");
		
		//Chained Xpath - when there is no attribute or inner text go for this method
		//The chains from div and search till image
		boolean status = driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
		System.out.println(status);
		
		/*some examples for contains and text()
		<div></div>
		//div[contains(text(),'')] ---> its empty text give this
		//[contains(.,’ ‘)] ---> instead of text() -- give .
		 */
		
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
