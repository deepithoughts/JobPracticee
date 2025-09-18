package SeleniumPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Program3 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		String expResult="हिन्दी";
		
		List<WebElement> actResult = driver.findElements(By.xpath("//div[@id='SIvCob']/a"));
		
		int totallang = actResult.size();
		
		if(actResult.get(totallang-1).getText().equalsIgnoreCase(expResult))
		{
			System.out.println("Hindi Found");
		}
		else
		{
			System.out.println("Hindi is not Found");
		}
		
	}

}
