package AssignmentsSeleniumPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class ChkBoxRadioProgram {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practice.expandtesting.com/radio-buttons");
		driver.manage().window().maximize();
		
		//Check Total no of Radio Buttons in a Page
		List<WebElement> totalRD = driver.findElements(By.xpath("//div[@class='row']"));
		System.out.println(totalRD.size());
		
		//Click Red color Radio Button
		WebElement Rd = driver.findElement(By.xpath("//input[@id='red']"));
		System.out.println(Rd.isSelected());
		
		Thread.sleep(2000);
		Rd.click();
		
		//CheckBoxes

	}
	

}
