package AssignmentsSeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Assignment1 {

	public static void main(String[] args) {

		//Launching the browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();	
		
		//Get total number of links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		//Total number of images
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size());
		
		//Click on Any product link using linkText /partialLinkText
		//driver.findElement(By.linkText("Nokia lumia 1520")).click();
		driver.findElement(By.partialLinkText("Nokia")).click();
		
	}

}
