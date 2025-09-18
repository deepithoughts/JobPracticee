package SeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Program2 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.google.com/");

		String expResult="हिन्दी";

		String ActualResult= driver.findElement(By.xpath("//a[text()='हिन्दी']")).getText();

		if(expResult.equalsIgnoreCase(ActualResult))
		{
			System.out.println("Hindi Found");
		}


	}

}
