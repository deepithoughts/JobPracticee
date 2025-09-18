package MouseEventsPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		//The form is inside iFrame so switch to IFrame
		driver.switchTo().frame("iframeResult");
		
		WebElement box1= driver.findElement(By.xpath("input[@id='field1']"));
		WebElement box2= driver.findElement(By.xpath("input[@id='field2']"));
		WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		box1.clear();
		box1.sendKeys("Welcome");
		
		//Double Click action to perform
		Actions act = new Actions(driver);
		act.contextClick(button).perform();
		
		//Validation to confirm the value present
		String text = box2.getAttribute("value");
		System.out.println(text);
		
		if(text.equals("Welcome"))
		{
			System.out.println("The text is equal");
		}
		else
		{
			System.out.println("The text is not equal");
		}
		
		
		
		
		
	}

}
