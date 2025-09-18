package seleniumPrograms;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*1) Launch browser (chrome)
2) Open URL  https://demo.nopcommerce.com/
3) Validate title should be   "nopCommerce demo store"
4) close page*/

public class FirstSeleniumProgram {

	public static void main(String[] args) {

		//1.Launch Browser
		//ChromeDriver driver = new ChromeDriver(); this also can be used
		
		//Chrome Browser
		WebDriver driver = new ChromeDriver(); //This is upcasting
		
		//2. Ooen URL
		driver.get("https://demo.opencart.com/");
		
		//Validate the title from Application - Your Store
		String actualTitle = "Your Store";
		if(actualTitle.equals("Your Store"))
		{
			System.out.println("Test case Passed");
		}
		else
		{
			System.out.println("Test case Failed");
		}
		
		
		//4. Close the Browser
		//driver.quit();
		driver.close();
		
		
		
	}

}
