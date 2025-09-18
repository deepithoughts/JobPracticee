package CheckBoxRadioButton;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleRadioButtons {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		
		WebElement male_rd= driver.findElement(By.xpath("//input[@id='male']"));
		WebElement female_rd= driver.findElement(By.xpath("//input[@id='female']"));
		
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		
		male_rd.click();

		
		
		
		
		
		
		
		
		
		
		
	}

}
