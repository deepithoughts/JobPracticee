package WaitsDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitsDemo {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		//Always specify after the driver starts and it runs until the driver is closed
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //This line is enough for the whole code and it applies to all
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
			
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	}

}
