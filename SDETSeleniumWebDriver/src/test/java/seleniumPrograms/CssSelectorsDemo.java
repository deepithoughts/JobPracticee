package seleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*tag id				tag#id
tag class				tag.classname 
tag attribute   		tag[attribute="value"]
tag class attribute 	tag.classname[attribute="value"]*/
		
public class CssSelectorsDemo {

	public static void main(String[] args) {

		//Launch Browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//Tag id - write with tagname or not its ok
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-shirts");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-shirts");
		
		//Tag classname
		//search-box-text ui-autocomplete-input )Taking only first part is also ok to search)
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-shirts");
		
		//Tag Attribute
		//driver.findElement(By.cssSelector("input[name='q']")).sendKeys("T-shirts");
		
		//Tag classname attribute
		//This will be chosen when both the class name has same values we will go to next attribute,
		//since it is locating a group of webelement
		driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("T-shirts");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

