package AssignmentsSeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*tag id				tag#id
tag class				tag.classname 
tag attribute   		tag[attribute="value"]
tag class attribute 	tag.classname[attribute="value"]*/

public class CssLocatorAssign {

	public static void main(String[] args) {
		
		//Launch the web Browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//1. tag id
		//driver.findElement(By.cssSelector("#search")).sendKeys("Apple");
		
		//2. tag classname
		//driver.findElement(By.cssSelector(".form-control")).sendKeys("Apple");
		
		//3. tag attribute
		//driver.findElement(By.cssSelector("input[name='search']")).sendKeys("Apple");
		
		//4 tag classname attribute
		//driver.findElement(By.cssSelector("input.form-control[name='search']")).sendKeys("Canon");
		
		
		
		
		
		
		
		
		
		

	}

}
