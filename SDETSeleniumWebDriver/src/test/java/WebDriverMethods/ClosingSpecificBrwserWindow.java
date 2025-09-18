package WebDriverMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrwserWindow {

	public static void main(String[] args) {

		//Close the specific window opened -- Interview Question
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowsID = driver.getWindowHandles();
		
		for(String winID :windowsID )
		{
			String title = driver.switchTo().window(winID).getTitle();
			System.out.println(title);
			
			if(title.equals("Human Resources Management Software | OrangeHRM") || title.equals("Some randomn title"))
			{
				driver.close();
			}
		}
		
		
		
		
		
		
		
	}

}
