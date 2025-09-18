package WebDriverMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethodsDemo {

	public static void main(String[] args) throws InterruptedException {

		//Launch Browser
		WebDriver driver = new ChromeDriver();
		
		//GEt  URL - we can access these methods through webDriver Instance	
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//GEt Title of the page
		System.out.println(driver.getTitle());
		
		//GEt current url of the page
		System.out.println(driver.getCurrentUrl());
		
		//Get pagesource of the url
		//System.out.println(driver.getPageSource());
		
		//Get window handle - Return ID of the single window
		String windowId = driver.getWindowHandle();
		System.out.println("Single window ID :" + windowId);
		
		//GEt Window handles - returns ID of multiple browser window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click(); //This will open new browser window
		
		Set<String> windowIDS = driver.getWindowHandles(); //ID is stored in Set bcos it dont accpet duplicate
		//and Window ID's are unique
		System.out.println(windowIDS);
		
		
		
		
		
		
	}

}
