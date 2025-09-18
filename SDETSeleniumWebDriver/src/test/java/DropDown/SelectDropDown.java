package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpdown = driver.findElement(By.xpath("//select[@id='country']"));
		//We need to use Select class if the drop down is in select tag in HTML page
		Select drop = new Select(drpdown);
		
		//Select option from the drop down
		drop.selectByVisibleText("United Kingdom");
		drop.selectByIndex(3);
		drop.selectByValue("canada");
		
		//Capture all the options from the drop
		List<WebElement> options = drop.getOptions();
		System.out.println(options);
		
		//Print the options in the dropdown in enhanced for loop
		
		for (WebElement op:options)
		{
			System.out.println(op.getText());
		}
		
		//Print all options using iteration for loop
		
		for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
