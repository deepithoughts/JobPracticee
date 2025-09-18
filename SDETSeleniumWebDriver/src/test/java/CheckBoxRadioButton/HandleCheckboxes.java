package CheckBoxRadioButton;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		
		//Select specific CheckBox
		driver.findElement(By.xpath("//input[@id='monday']")).click();
		
		//Total number of checkboxes
		List<WebElement> chkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Total number of checkboxes : " + chkboxes.size());
		
		//Select all the checkboxes
		for(int i=0;i<chkboxes.size();i++)
		{
			chkboxes.get(i).click();
		}
		
		//Enhanced for loop
		for(WebElement chkbx : chkboxes)
		{
			chkbx.click();
		}
		
		//Select last 2 Checkboxes
		// total Number of checkboxes-how many checkboxes to be selected= starting index
		//7-3= 4 ( starting index)
		
		for(int i=4;i<chkboxes.size();i++)
		{
			chkboxes.get(i).click();
		}
		
		//Select first 2 checkboxes
		for(int i=0;i<3;i++)
		{
			chkboxes.get(i).click();
		}
		
		//Or write this way
		for(int i=0;i<chkboxes.size();i++)
		{
			if(i<2)
			{
				chkboxes.get(i).click();
			}
		
		}
		
		//clear/Uncheck checkboxes
		//Using normal for loop
		for(int i=0;i<3;i++)
		{
			chkboxes.get(i).click();
		}
		
		Thread.sleep(4000);
		
		for(int i=0;i<chkboxes.size();i++)
		{
			if(chkboxes.get(i).isSelected())
			{
			chkboxes.get(i).click();
			}
		}
		
		for(WebElement chkbox:chkboxes)
		{
			if(chkbox.isSelected())
			{
				chkbox.click();
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
