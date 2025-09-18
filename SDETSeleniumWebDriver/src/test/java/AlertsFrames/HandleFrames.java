package AlertsFrames;

import java.time.Duration;

import org.apache.hc.core5.http2.frame.Frame;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//4 ways we can use frame as
		/*
		driver.switchTo().frame(name)
		driver.switchTo().frame(id)
		driver.switchTo().frame(WebElement)
		driver.switchTo().frame(index)
		 */
		//Frame1
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.cssSelector("input[name='mytext1']")).sendKeys("Hello");
		driver.switchTo().defaultContent(); //Now the control will not be in the frame instead it goes to main webpage
		//so that we can perform other operations
		
		
		//Frame2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Automation");
		
		driver.switchTo().defaultContent();
		
		//Frame3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("programming");
		
		//Switch to Inner Frame - It is part of Frame 3
		driver.switchTo().frame(0); //Switched to inner frame, index starts with 0 and if u want to move to other frame write index as 1
		
		//Opens the link for inner frame page and perform radio button action
		driver.findElement(By.xpath("//div[@id='i5']//div[@class='AB7Lab Id5V1']")).click();

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
