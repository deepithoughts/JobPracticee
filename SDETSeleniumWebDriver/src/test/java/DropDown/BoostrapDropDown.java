package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BoostrapDropDown {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		//Click the dropdown box
		driver.findElement(By.xpath("//span[@class='multiselect-selected-text']")).click();
		//or write like this
		//driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		//1) Select Single option
		driver.findElement(By.xpath("//input[@value='Bootstrap']")).click();
		
		//2)Capture all options and find the size
		List<WebElement> options = driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]/li"));
		System.out.println(options.size());
		
		//3)Printing options from dropdown
		for(WebElement op:options)
		{
			System.out.println(op.getText());
			
		}
		
		//4)Print all options through normal for loop
		
		for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
		}
		
		//5) Select multiple options in dropdown
		for(WebElement op: options)
		{
			String option = op.getText();
			if(option.equals("Java") || option.equals("Pythn") || option.equals("MySQL"))
			{
				op.click();
			}
		}
		
		
		
		
		
		
	}

}
