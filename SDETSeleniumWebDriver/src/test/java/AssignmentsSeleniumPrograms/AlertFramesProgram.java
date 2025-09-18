package AssignmentsSeleniumPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertFramesProgram {

	public static void main(String[] args) throws InterruptedException {

		//Alerts
		WebDriver driver=new ChromeDriver();
		
		//driver.get("https://mypage.rediff.com/login/dologin");
		//driver.manage().window().maximize();
		//The page is not loading to write the program
		
		
		//Frames
		driver.get("https://ui.vision/demo/webtest/frames/");
		//driver.manage().window().maximize();
		WebElement frame5= driver.findElement(By.cssSelector("frame[src='frame_5.html']"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("input[name='mytext5']")).sendKeys("Hello");
		
		//Switch to Inner Frame
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("a[href='https://a9t9.com']")).click();
		Thread.sleep(2000);
		
		//Opens the link of the inner frame and capture the title
		String text = driver.findElement(By.cssSelector("img[alt='Ui.Vision by a9t9 software - Image-Driven Automation']")).getText();
		System.out.println(text);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	

}
