package AlertsFrames;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HnadleAlerts {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1) Normal Alert with OK Button
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); //Opens the Alert box
		Thread.sleep(5000);
		
		Alert myalert = driver.switchTo().alert(); //Alert is an Interface here
		driver.switchTo().alert().accept(); //used to click ok
		driver.switchTo().alert().dismiss(); //Used to click cancel
		
		//2)Prompt Alert - Input Box
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click(); //Opens alert box
		Thread.sleep(5000);
		
		Alert alert= driver.switchTo().alert();
		System.out.println(alert.getText()); //I am JS Prompt
		
		alert.sendKeys("Welcome"); //The message will not be visible when running in automation but the results will be displayed
		alert.accept(); //Click ok
		
		//Under the Result Box doing validation
		String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
		
		if(res.contains("Welcome"))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
