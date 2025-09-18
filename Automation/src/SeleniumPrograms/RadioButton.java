package SeleniumPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButton {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();

		//1st way
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value=1]")).click(); //Female
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value=2]")).click(); //Male
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value=-1]")).click(); //Custom
		
		//2nd way
		List<WebElement> radiobtn = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total Radio Button :" + radiobtn.size() );
		System.out.println(radiobtn.get(0).isSelected()); //false
		System.out.println(radiobtn.get(1).isEnabled()); //true
		System.out.println(radiobtn.get(2).isDisplayed()); //true
		Thread.sleep(2000);
		radiobtn.get(1).click(); //Male
		
		
		//3rd way
		List<WebElement> radioText = driver.findElements(By.xpath("//label[@class='_58mt']"));
		System.out.println("Total Radio Button Text:" + radioText.size() );
		String expResult = "Female";
		for(int i=0;i<radioText.size();i++)
		{
			if(radioText.get(i).getText().equalsIgnoreCase(expResult))
			{
				radioText.get(i).click();
				System.out.println(expResult + "Clicked");
			}
		}
		
	}

}
