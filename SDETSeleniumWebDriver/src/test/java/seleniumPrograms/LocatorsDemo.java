package seleniumPrograms;

import java.util.List;

import org.openqa.selenium.By;
//Importing packages -- ctrl+shift+o
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {

		//Launch the browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/"); //Dont use www, but use https
		
		/*WebElement searchBox=driver.findElement(By.name("search"));
		searchBox.sendKeys("MacBook");*/
		
		//Write code in single line
		driver.findElement(By.name("search")).sendKeys("MacBook");
		
		//Find locator id:
		WebElement logo = driver.findElement(By.id("logo"));
		boolean status=logo.isDisplayed(); //true
		System.out.println(status);
		
		//Link Text and Partial Link Text
		//Partial Link Text is not mostly used bcos it will display the first link comes in webpage rather than clicking the one we wanted
		
		driver.findElement(By.linkText("Tablets")).click(); //Preferable
		driver.findElement(By.partialLinkText("Tab")).click(); //Not mostly prefarable
		
		//Classname - mostly used to when there a group/multiple webelements
		List<WebElement> headerLink = driver.findElements(By.className("list-inline-item"));
		System.out.println(headerLink.size());
		
		//Tagname - mostly used to when there a group/multiple webelements
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size());
		
		//Difference between FindElement and FindElements()
		WebElement element = driver.findElement(By.id("xyz")); //No such element exception will be thrown
		
		List<WebElement> ele = driver.findElements(By.id("xyz"));
		System.out.println(ele.size()); //Returns 0 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
